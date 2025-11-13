package pe.msaccount_studentcode.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import pe.msaccount_studentcode.entity.StoreAccount;

import java.util.Optional;

public interface SystemAccountRepository extends JpaRepository<StoreAccount, Integer> {
    Optional<StoreAccount> findByEmailAndPassword(String email, String password);
}