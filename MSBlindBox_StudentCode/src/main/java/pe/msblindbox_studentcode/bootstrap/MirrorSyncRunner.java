package pe.msblindbox_studentcode.bootstrap;


import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import pe.msblindbox_studentcode.client.BrandClient;
import pe.msblindbox_studentcode.repo.BlindBoxRepository;

@Configuration
@RequiredArgsConstructor
public class MirrorSyncRunner implements CommandLineRunner {

    private final BlindBoxRepository boxRepo;
    private final BrandClient brandClient;

    @Override
    public void run(String... args) {
        // Đồng bộ ALL bản ghi hiện có sang Brand mirror (idempotent)
        boxRepo.findAll().forEach(b -> {
            brandClient.mirrorUpsert(new BrandClient.MirrorPayload(
                    b.getBlindBoxId(), b.getBrandId(), b.getCategoryId(),
                    b.getName(), b.getRarity(), b.getPrice(), b.getReleaseDate(), b.getStock()
            ));
        });
    }
}