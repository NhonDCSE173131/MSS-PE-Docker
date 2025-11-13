package pe.msbrand_studentcode.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import pe.msbrand_studentcode.entity.Brand;

public interface BrandRepository extends JpaRepository<Brand, Integer> {}