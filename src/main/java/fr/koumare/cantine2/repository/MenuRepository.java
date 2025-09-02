package fr.koumare.cantine2.repository;

import fr.koumare.cantine2.model.Menu;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MenuRepository extends JpaRepository<Menu, Long> {
}
