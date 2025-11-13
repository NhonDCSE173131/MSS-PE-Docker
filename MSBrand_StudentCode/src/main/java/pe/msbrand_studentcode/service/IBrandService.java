package pe.msbrand_studentcode.service;

import pe.msbrand_studentcode.dto.BrandDTO;

import java.util.List;

public interface IBrandService {
    List<BrandDTO> findAll();
    BrandDTO findById(Integer id);
    void increaseStat(Integer id);
    void decreaseStat(Integer id);
}