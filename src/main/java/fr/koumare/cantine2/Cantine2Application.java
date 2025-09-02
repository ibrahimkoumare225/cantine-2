package fr.koumare.cantine2;

import fr.koumare.cantine2.model.Menu;
import fr.koumare.cantine2.model.Plat;
import fr.koumare.cantine2.repository.MenuRepository;
import fr.koumare.cantine2.repository.PlatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.Instant;

@RequiredArgsConstructor
@SpringBootApplication
public class Cantine2Application implements CommandLineRunner {

    private final PlatRepository platRepository;
    private final MenuRepository menuRepository;
    public static void main(String[] args) {
        SpringApplication.run(Cantine2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {

       /* Plat plat1 = new Plat(null,"garba","plat ivoirien");
        Plat plat2 = new Plat(null,"foutou sauce graine","plat voirien");
        Plat plat3 = new Plat(null,"foutou sauce gbagbassou","plat voirien");
        Menu menu1 = new Menu(null, Instant.now(),plat1);
        Menu menu2 = new Menu(null, Instant.now(),plat2);
        Menu menu3 = new Menu(null, Instant.now(),plat3);
        menuRepository.save(menu1);
        menuRepository.save(menu2);
        menuRepository.save(menu3);*/
    }
}
