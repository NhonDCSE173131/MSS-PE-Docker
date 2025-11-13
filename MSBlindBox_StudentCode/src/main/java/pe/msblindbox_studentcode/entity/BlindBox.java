package pe.msblindbox_studentcode.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;

@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
@Entity @Table(name="BlindBoxes")
public class BlindBox {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer blindBoxId;
    @Column(nullable=false, length=255) private String name;
    @Column(nullable=false) private Integer categoryId; // logical FK -> Category
    @Column(nullable=false) private Integer brandId;    // logical FK -> Brand (service khác)
    @Column(length=50) private String rarity;
    @Column(precision=10, scale=2) private BigDecimal price;
    private LocalDate releaseDate;
    private Integer stock;
}