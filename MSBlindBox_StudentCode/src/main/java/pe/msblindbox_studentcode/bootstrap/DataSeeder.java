package pe.msblindbox_studentcode.bootstrap;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import pe.msblindbox_studentcode.entity.BlindBox;
import pe.msblindbox_studentcode.entity.BlindBoxCategory;
import pe.msblindbox_studentcode.repo.BlindBoxRepository;
import pe.msblindbox_studentcode.repo.CategoryRepository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Configuration
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final CategoryRepository catRepo;
    private final BlindBoxRepository boxRepo;

    @Override public void run(String... args) {
        if (catRepo.count()==0){
            catRepo.saveAll(List.of(
                    BlindBoxCategory.builder().categoryName("Fantasy").description("Mystical creatures, wizards, and legendary beings.").rarityLevel("Common to Ultra Rare").priceRange("$10 - $60").totalBoxes(0).build(),
                    BlindBoxCategory.builder().categoryName("Gaming").description("Blind boxes featuring characters from popular video games.").rarityLevel("Common to Epic").priceRange("$25 - $70").totalBoxes(0).build(),
                    BlindBoxCategory.builder().categoryName("Sci-Fi").description("Space, futuristic themes, and robotic collectibles.").rarityLevel("Rare to Legendary").priceRange("$30 - $80").totalBoxes(0).build(),
                    BlindBoxCategory.builder().categoryName("Anime").description("Popular anime characters and themed mystery figures.").rarityLevel("Common to Legendary").priceRange("$15 - $100").totalBoxes(0).build(),
                    BlindBoxCategory.builder().categoryName("Steampunk").description("Victorian-era inspired mechanical and fantasy figures.").rarityLevel("Rare to Epic").priceRange("$100 - $190").totalBoxes(0).build()
            ));
        }
        if (boxRepo.count()==0){
            DateTimeFormatter f = DateTimeFormatter.ofPattern("M/d/yyyy");
            boxRepo.saveAll(List.of(
                    BlindBox.builder().name("Mystic Creatures Series 1").categoryId(1).brandId(1).rarity("Rare").price(new BigDecimal("29.99")).releaseDate(LocalDate.parse("1/15/2024",f)).stock(150).build(),
                    BlindBox.builder().name("Cyberpunk Warriors").categoryId(2).brandId(2).rarity("Ultra Rare").price(new BigDecimal("49.99")).releaseDate(LocalDate.parse("11/20/2023",f)).stock(75).build(),
                    BlindBox.builder().name("Fantasy Legends").categoryId(1).brandId(1).rarity("Common").price(new BigDecimal("19.99")).releaseDate(LocalDate.parse("2/10/2024",f)).stock(200).build(),
                    BlindBox.builder().name("Space Explorers").categoryId(3).brandId(3).rarity("Epic").price(new BigDecimal("59.99")).releaseDate(LocalDate.parse("12/5/2023",f)).stock(50).build(),
                    BlindBox.builder().name("Neon Anime Stars").categoryId(4).brandId(1).rarity("Legendary").price(new BigDecimal("99.99")).releaseDate(LocalDate.parse("3/1/2024",f)).stock(25).build(),
                    BlindBox.builder().name("Retro Arcade Heroes").categoryId(2).brandId(2).rarity("Common").price(new BigDecimal("24.99")).releaseDate(LocalDate.parse("1/30/2024",f)).stock(180).build(),
                    BlindBox.builder().name("Mythical Beasts Collection").categoryId(1).brandId(3).rarity("Ultra Rare").price(new BigDecimal("54.99")).releaseDate(LocalDate.parse("10/10/2023",f)).stock(60).build(),
                    BlindBox.builder().name("Superhero Legends").categoryId(3).brandId(2).rarity("Rare").price(new BigDecimal("39.99")).releaseDate(LocalDate.parse("2/20/2024",f)).stock(120).build(),
                    BlindBox.builder().name("Steampunk Adventurers").categoryId(2).brandId(3).rarity("Epic").price(new BigDecimal("69.99")).releaseDate(LocalDate.parse("12/15/2023",f)).stock(40).build(),
                    BlindBox.builder().name("Kawaii Anime Pets").categoryId(4).brandId(1).rarity("Common").price(new BigDecimal("14.99")).releaseDate(LocalDate.parse("3/5/2024",f)).stock(250).build()
            ));
        }
    }
}
