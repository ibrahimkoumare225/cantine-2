package fr.koumare.cantine2.repository;
import fr.koumare.cantine2.model.Plat;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlatRepository extends JpaRepository<Plat, Long> {

    List<Plat> findByNameContainingIgnoreCase(String name);
}
