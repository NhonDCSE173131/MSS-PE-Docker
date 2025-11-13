package pe.msblindbox_studentcode.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="BlindBoxCategories")
public class BlindBoxCategory {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY) private Integer categoryId;
    @Column(length=255) private String categoryName;
    @Column(columnDefinition="TEXT") private String description;
    @Column(length=50) private String rarityLevel;
    @Column(length=100) private String priceRange;
    @Column(nullable=false) private Integer totalBoxes = 0; // để update thống kê
}