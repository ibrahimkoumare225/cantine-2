package fr.koumare.cantine2.services.impl;

import fr.koumare.cantine2.model.Menu;
import fr.koumare.cantine2.model.Plat;
import fr.koumare.cantine2.repository.MenuRepository;
import fr.koumare.cantine2.repository.PlatRepository;
import fr.koumare.cantine2.services.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class MenuServiceImpl implements MenuService {

    private final MenuRepository menuRepository;
    private final PlatRepository platRepository;

    @Override
    public Menu saveMenu(Menu menu) {
        if(menu.getPlat()!=null && menu.getPlat().getId()!=null){
            Optional<Plat> platOptional = platRepository.findById(menu.getPlat().getId());
            platOptional.ifPresent(menu::setPlat);
        }
        return menuRepository.save(menu);
    }

    @Override
    public Menu findById(Long id) {
        return menuRepository.findById(id).orElse(null);
    }

    @Override
    public void deleteById(Long id) {
        menuRepository.deleteById(id);
    }

    @Override
    public List<Menu> findAll() {
        return new ArrayList<>(menuRepository.findAll());
    }

    @Override
    public Menu updateMenu(Menu menu) {
        Menu existingMenu = menuRepository.findById(menu.getId()).orElseThrow(()->new IllegalArgumentException("Menu not found"));
        if(existingMenu.getCreationDate()!=null){
            existingMenu.setCreationDate(menu.getCreationDate());
        }
        if(existingMenu.getPlat()!=null){
            existingMenu.setPlat(menu.getPlat());
        }
        return menuRepository.save(existingMenu);
    }
}
