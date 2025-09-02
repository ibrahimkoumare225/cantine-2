package fr.koumare.cantine2.controller;

import fr.koumare.cantine2.model.Menu;
import fr.koumare.cantine2.services.MenuService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@RequiredArgsConstructor
@Controller
public class MenuController {
    private final MenuService menuService;

    @GetMapping("/menusHome")
    public String menusHome(Model model) {
        List <Menu> menu = menuService.findAll();
        model.addAttribute("menus", menu);
        return "dynamic/menus";
    }

    @GetMapping("/menuDelet/{id}")
    public String menuDelete(@PathVariable Long id) {
        menuService.deleteById(id);
        return "redirect:/menusHome";
    }

    @GetMapping("/addMenu")
    public String addMenu(Model model) {
        model.addAttribute("menu", new Menu());
        return "dynamic/formsMenu";
    }

    @PostMapping("menusHome")
    public String saveMenu(Menu menu) {
        menuService.saveMenu( menu );
        return "redirect:/menusHome";
    }

    @GetMapping("/menuEdit/{id}")
    public String updateMenu(@PathVariable Long id, Model model) {
        Menu menu = menuService.findById(id);
        if(menu != null) {
            model.addAttribute("menu", menu);
            return "dynamic/formsMenu";
        }
        else{
            return "redirect:/";
        }
    }
}
