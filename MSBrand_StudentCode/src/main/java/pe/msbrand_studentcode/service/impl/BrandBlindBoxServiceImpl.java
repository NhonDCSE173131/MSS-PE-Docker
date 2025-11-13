package pe.msbrand_studentcode.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.msbrand_studentcode.dto.BrandBlindBoxUpsertRequest;
import pe.msbrand_studentcode.repo.BrandBlindBoxRepository;
import pe.msbrand_studentcode.service.IBrandBlindBoxService;
import pe.msbrand_studentcode.entity.BrandBlindBox;

@Service
@RequiredArgsConstructor
@Transactional
public class BrandBlindBoxServiceImpl implements IBrandBlindBoxService {

    private final BrandBlindBoxRepository repo;

    @Override
    public void upsert(BrandBlindBoxUpsertRequest r) {
        var b = repo.findById(r.blindBoxId()).orElseGet(BrandBlindBox::new);
        b.setBlindBoxId(r.blindBoxId());
        b.setBrandId(r.brandId());
        b.setCategoryId(r.categoryId());
        b.setName(r.name());
        b.setRarity(r.rarity());
        b.setPrice(r.price());
        b.setReleaseDate(r.releaseDate());
        b.setStock(r.stock());
        repo.save(b);
    }

    @Override
    public void delete(Integer blindBoxId) {
        repo.deleteById(blindBoxId);
    }
}