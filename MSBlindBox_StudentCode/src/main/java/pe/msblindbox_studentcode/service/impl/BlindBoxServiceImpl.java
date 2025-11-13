package pe.msblindbox_studentcode.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.msblindbox_studentcode.client.BrandClient;
import pe.msblindbox_studentcode.dto.BlindBoxViewDTO;
import pe.msblindbox_studentcode.dto.UpsertBlindBoxRequest;
import pe.msblindbox_studentcode.entity.BlindBox;
import pe.msblindbox_studentcode.exception.ApiException;
import pe.msblindbox_studentcode.repo.BlindBoxRepository;
import pe.msblindbox_studentcode.repo.CategoryRepository;
import pe.msblindbox_studentcode.service.IBlindBoxService;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;

@Service
@RequiredArgsConstructor
@Transactional
public class BlindBoxServiceImpl implements IBlindBoxService {

    private final BlindBoxRepository boxRepo;
    private final CategoryRepository catRepo;
    private final BrandClient brandClient;

    private void validate(UpsertBlindBoxRequest r){
        if (r.name().length() <= 10) throw new ApiException("NAME_TOO_SHORT","Name must > 10 chars",400);
        if (r.stock() < 1 || r.stock() > 100) throw new ApiException("STOCK_OUT_OF_RANGE","1<=stock<=100",400);
        // các field còn lại đã @NotNull/@NotBlank
        catRepo.findById(r.categoryId()).orElseThrow(() -> new ApiException("CATEGORY_NOT_FOUND","Category not found",404));
        brandClient.get(r.brandId()); // nếu 404 -> ném lỗi
    }

    private BlindBoxViewDTO toView(BlindBox b){
        var cat = catRepo.findById(b.getCategoryId()).orElseThrow();
        var brand = brandClient.get(b.getBrandId());
        return new BlindBoxViewDTO(
                b.getBlindBoxId(), b.getName(),
                b.getCategoryId(), cat.getCategoryName(),
                b.getBrandId(), brand.brandName(),
                b.getRarity(), b.getPrice(), b.getReleaseDate(), b.getStock()
        );
    }

    @Override @Transactional(readOnly = true)
    public List<BlindBoxViewDTO> list() {
        return boxRepo.findAllDesc().stream().map(this::toView).toList();
    }

    @Override
    public BlindBoxViewDTO add(UpsertBlindBoxRequest r) {
        validate(r);
        var b = BlindBox.builder()
                .name(r.name())
                .categoryId(r.categoryId())
                .brandId(r.brandId())
                .rarity(r.rarity())
                .price(r.price())
                .stock(r.stock())
                .releaseDate(LocalDate.now()) // phải = ngày hiện tại
                .build();
        var saved = boxRepo.save(b);
        brandClient.mirrorUpsert(new BrandClient.MirrorPayload(
                saved.getBlindBoxId(), saved.getBrandId(), saved.getCategoryId(),
                saved.getName(), saved.getRarity(), saved.getPrice(), saved.getReleaseDate(), saved.getStock()
        ));

        // update related microservices & local stats
        brandClient.increase(saved.getBrandId());
        var cat = catRepo.findById(saved.getCategoryId()).orElseThrow();
        cat.setTotalBoxes(cat.getTotalBoxes()+1);
        catRepo.save(cat);

        return toView(saved);
    }

    @Override
    public BlindBoxViewDTO update(Integer id, UpsertBlindBoxRequest r) {
        validate(r);
        var b = boxRepo.findById(id).orElseThrow(() -> new ApiException("BOX_NOT_FOUND","BlindBox not found",404));

        // nếu đổi brand/category, chuẩn bị cập nhật thống kê
        boolean brandChanged = !Objects.equals(b.getBrandId(), r.brandId());
        boolean catChanged = !Objects.equals(b.getCategoryId(), r.categoryId());
        Integer oldBrand = b.getBrandId();
        Integer oldCat = b.getCategoryId();

        b.setName(r.name());
        b.setCategoryId(r.categoryId());
        b.setBrandId(r.brandId());
        b.setRarity(r.rarity());
        b.setPrice(r.price());
        b.setStock(r.stock());
        b.setReleaseDate(LocalDate.now()); // rule: current date
        var saved = boxRepo.save(b);

        // cập nhật thống kê nếu thay đổi
        if (brandChanged) { brandClient.decrease(oldBrand); brandClient.increase(saved.getBrandId()); }
        if (catChanged) {
            var oc = catRepo.findById(oldCat).orElseThrow(); oc.setTotalBoxes(Math.max(0, oc.getTotalBoxes()-1)); catRepo.save(oc);
            var nc = catRepo.findById(saved.getCategoryId()).orElseThrow(); nc.setTotalBoxes(nc.getTotalBoxes()+1); catRepo.save(nc);
        }

        return toView(saved);
    }

    @Override
    public void delete(Integer id) {
        var b = boxRepo.findById(id).orElseThrow(() -> new ApiException("BOX_NOT_FOUND","BlindBox not found",404));
        brandClient.mirrorDelete(b.getBlindBoxId());
        boxRepo.delete(b);
        brandClient.decrease(b.getBrandId());
        var cat = catRepo.findById(b.getCategoryId()).orElseThrow();
        cat.setTotalBoxes(Math.max(0, cat.getTotalBoxes()-1));
        catRepo.save(cat);
    }
}
