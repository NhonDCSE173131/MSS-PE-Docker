package pe.msblindbox_studentcode.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.msblindbox_studentcode.entity.BlindBoxCategory;

public interface CategoryRepository extends JpaRepository<BlindBoxCategory,Integer> {}
