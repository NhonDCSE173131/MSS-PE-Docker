package pe.msbrand_studentcode.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "Brands")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer brandId;

    @Column(nullable = false, length = 100)
    private String brandName;

    @Column(length = 100)
    private String countryOfOrigin;

    @Column(nullable = false)
    private Integer totalBoxes = 0;
}

