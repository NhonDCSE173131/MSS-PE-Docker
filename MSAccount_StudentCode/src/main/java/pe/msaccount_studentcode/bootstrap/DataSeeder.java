package pe.msaccount_studentcode.bootstrap;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import pe.msaccount_studentcode.entity.StoreAccount;
import pe.msaccount_studentcode.repo.SystemAccountRepository;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final SystemAccountRepository repo;

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;
        var data = List.of(
                StoreAccount.builder().username("adminsys").email("admin@blindboxes.vn").password("@2").role(1).isActive(true).build(),
                StoreAccount.builder().username("johndoe").email("john@blindboxes.vn").password("@2").role(4).isActive(true).build(),
                StoreAccount.builder().username("modmichel").email("michel@blindboxes.vn").password("@2").role(2).isActive(true).build(),
                StoreAccount.builder().username("vanvan").email("vanavan@blindboxes.vn").password("@2").role(4).isActive(false).build(),
                StoreAccount.builder().username("devops").email("dev@blindboxes.vn").password("@2").role(3).isActive(true).build()
        );
        repo.saveAll(data);
    }
}