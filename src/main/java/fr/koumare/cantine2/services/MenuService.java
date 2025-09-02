package fr.koumare.cantine2.services;

import fr.koumare.cantine2.model.Menu;
import fr.koumare.cantine2.model.Plat;

import java.util.List;

public interface MenuService {

    Menu saveMenu(Menu menu);
    Menu findById(Long id);
    void deleteById(Long id);
    List<Menu> findAll();
    Menu updateMenu(Menu menu);
}
