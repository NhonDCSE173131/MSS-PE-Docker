package pe.msblindbox_studentcode.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record BlindBoxViewDTO(
        Integer blindBoxId, String name,
        Integer categoryId, String categoryName,
        Integer brandId, String brandName,
        String rarity, BigDecimal price, LocalDate releaseDate, Integer stock
) {}
