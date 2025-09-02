package fr.koumare.cantine2.controller;

import fr.koumare.cantine2.model.Plat;
import fr.koumare.cantine2.services.PlatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;


@RequiredArgsConstructor
@Controller
public class PlatController {

    private final PlatService platService;

    @GetMapping("/platHome")
    public String platHome(Model model) {
        List <Plat> plat = platService.findAll();
        model.addAttribute("plats", plat);
        return "dynamic/plats";
    }

    @GetMapping("/platDelet/{id}")
    public String platDelete(@PathVariable Long id) {
        platService.deleteById(id);
        return "redirect:/platHome";
    }
    @GetMapping("/addPlat")
    public String addPlat(Model model) {
        model.addAttribute("plat", new Plat());
        return "dynamic/formsPlat";
    }

    @PostMapping("/platHome")
    public String savePlat(Plat plat) {
        platService.SavePlat(plat);
        return "redirect:/platHome";
    }

    @GetMapping("/platEdit/{id}")
    public String update(@PathVariable Long id, Model model) {
        Plat plat = platService.findById(id);
        if (plat != null) {
            model.addAttribute("plat", plat);
            return "dynamic/formsPlat";
        }
        else{
            return "redirect:/platHome";
        }
    }

    @GetMapping("/searchPlat")
    public String searchPlat(@RequestParam(name = "query", required = false) String name, Model model) {
        List<Plat> plats = platService.searchPlat(name);
        model.addAttribute("plats", plats);
        return "dynamic/plats";
    }
}
