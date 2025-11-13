package pe.msbrand_studentcode.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BrandBlindBoxUpsertRequest(
        Integer blindBoxId,
        Integer brandId,
        Integer categoryId,
        String name,
        String rarity,
        BigDecimal price,
        LocalDate releaseDate,
        Integer stock
) {}
