package pe.msbrand_studentcode.bootstrap;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import pe.msbrand_studentcode.entity.Brand;
import pe.msbrand_studentcode.repo.BrandRepository;

import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {

    private final BrandRepository repo;

    @Override
    public void run(String... args) {
        if (repo.count() > 0) return;
        var data = List.of(
                Brand.builder().brandName("POP MART").countryOfOrigin("China").totalBoxes(0).build(),
                Brand.builder().brandName("Funko").countryOfOrigin("USA").totalBoxes(0).build(),
                Brand.builder().brandName("Kidrobot").countryOfOrigin("USA").totalBoxes(0).build()
        );
        repo.saveAll(data);
    }
}