package pe.msblindbox_studentcode.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import pe.msblindbox_studentcode.entity.BlindBox;

import java.util.List;

public interface BlindBoxRepository extends JpaRepository<BlindBox,Integer> {
    @Query("select b from BlindBox b order by b.blindBoxId desc")
    List<BlindBox> findAllDesc();
}
