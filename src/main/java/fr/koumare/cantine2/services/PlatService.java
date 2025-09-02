package fr.koumare.cantine2.services;

import fr.koumare.cantine2.model.Plat;

import java.util.List;

public interface PlatService {

    Plat SavePlat(Plat plat);
    Plat findById(Long id);
    List<Plat> findAll();
    void deleteById(Long id);
    Plat updatePlat(Plat plat);
    List<Plat> searchPlat(String name);
}
