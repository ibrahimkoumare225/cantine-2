package fr.koumare.cantine2.services.impl;

import fr.koumare.cantine2.model.Plat;
import fr.koumare.cantine2.repository.PlatRepository;
import fr.koumare.cantine2.services.PlatService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@Service
public class PlatServiceImpl implements PlatService {

    private final PlatRepository platRepository;

    @Override
    public Plat SavePlat(Plat plat) {
        return platRepository.save(plat);
    }

    @Override
    public Plat findById(Long id) {
        return platRepository.findById(id).get();
    }

    @Override
    public List<Plat> findAll() {
        return new ArrayList<>(platRepository.findAll());
    }

    @Override
    public void deleteById(Long id) {
        platRepository.deleteById(id);
    }

    @Override
    public Plat updatePlat(Plat plat) {
        Plat plat1 = platRepository.findById(plat.getId()).orElseThrow(() -> new IllegalArgumentException("Plat not found"));
        if (plat1.getName() != null) {
            plat1.setName(plat1.getName());
        }
        if(plat1.getSummary() != null) {
            plat1.setSummary(plat1.getSummary());
        }
        return platRepository.save(plat1);
    }

    @Override
    public List<Plat> searchPlat(String name) {
        return platRepository.findByNameContainingIgnoreCase(name);
    }
}
