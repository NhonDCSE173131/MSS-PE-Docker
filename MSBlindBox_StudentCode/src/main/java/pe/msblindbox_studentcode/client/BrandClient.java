package pe.msblindbox_studentcode.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;

// client/BrandClient.java
@FeignClient(name="brandClient", url="${brand.service.url}")
public interface BrandClient {
    @GetMapping("/api/brands/{id}") BrandDTO get(@PathVariable Integer id);
    @PutMapping("/api/brands/{id}/stats/increase") void increase(@PathVariable Integer id);
    @PutMapping("/api/brands/{id}/stats/decrease") void decrease(@PathVariable Integer id);
    @PostMapping("/api/brands/blindboxes")
    void mirrorUpsert(@RequestBody MirrorPayload p);

    @DeleteMapping("/api/brands/blindboxes/{blindBoxId}")
    void mirrorDelete(@PathVariable Integer blindBoxId);

    record BrandDTO(Integer brandId, String brandName, String countryOfOrigin, Integer totalBoxes){}
    record MirrorPayload(
            Integer blindBoxId, Integer brandId, Integer categoryId,
            String name, String rarity, BigDecimal price, LocalDate releaseDate, Integer stock
    ) {}
}
