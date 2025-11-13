package pe.msblindbox_studentcode.dto;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record UpsertBlindBoxRequest(
        @NotBlank @Size(min = 11) String name,   // >10 ký tự
        @NotNull Integer categoryId,
        @NotNull Integer brandId,
        @NotBlank String rarity,
        @NotNull @Positive BigDecimal price,     // > 0
        @NotNull @Min(1) @Max(100) Integer stock // 1..100
) {}