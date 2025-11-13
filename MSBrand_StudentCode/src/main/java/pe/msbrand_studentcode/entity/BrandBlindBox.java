package pe.msbrand_studentcode.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "BlindBoxes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BrandBlindBox {

    @Id
    private Integer blindBoxId;

    @Column(nullable = false)
    private Integer brandId;

    private Integer categoryId;

    @Column(nullable = false, length = 200)
    private String name;

    @Column(length = 50)
    private String rarity;

    @Column(precision = 10, scale = 2)
    private BigDecimal price;

    private LocalDate releaseDate;

    private Integer stock;
}

