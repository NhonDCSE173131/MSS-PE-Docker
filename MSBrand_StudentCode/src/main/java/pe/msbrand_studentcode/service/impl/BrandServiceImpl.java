package pe.msbrand_studentcode.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.msbrand_studentcode.dto.BrandDTO;
import pe.msbrand_studentcode.entity.Brand;
import pe.msbrand_studentcode.exception.ApiException;
import pe.msbrand_studentcode.repo.BrandRepository;
import pe.msbrand_studentcode.service.IBrandService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class BrandServiceImpl implements IBrandService {

    private final BrandRepository repo;

    private BrandDTO toDTO(Brand b){
        return new BrandDTO(b.getBrandId(), b.getBrandName(), b.getCountryOfOrigin(), b.getTotalBoxes());
    }

    @Override
    public List<BrandDTO> findAll() {
        return repo.findAll().stream().map(this::toDTO).toList();
    }

    @Override
    public BrandDTO findById(Integer id) {
        var b = repo.findById(id)
                .orElseThrow(() -> new ApiException("BRAND_NOT_FOUND", "Brand not found", 404));
        return toDTO(b);
    }

    @Override
    @Transactional
    public void increaseStat(Integer id) {
        var b = repo.findById(id).orElseThrow(() -> new ApiException("BRAND_NOT_FOUND","Brand not found",404));
        b.setTotalBoxes(b.getTotalBoxes() + 1);
        repo.save(b);
    }

    @Override
    @Transactional
    public void decreaseStat(Integer id) {
        var b = repo.findById(id).orElseThrow(() -> new ApiException("BRAND_NOT_FOUND","Brand not found",404));
        b.setTotalBoxes(Math.max(0, b.getTotalBoxes() - 1));
        repo.save(b);
    }
}
