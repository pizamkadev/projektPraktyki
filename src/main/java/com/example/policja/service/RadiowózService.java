package com.example.policja.service;

import com.example.policja.model.Jednostka;
import com.example.policja.model.Radiowóz;
import com.example.policja.repository.JednostkaRepoditory;
import com.example.policja.repository.RadiowózRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RadiowózService {
    private final RadiowózRepository radiowózRepository;

    public List<Radiowóz> findAll() {
        return radiowózRepository.findAll();
    }

    public List<Radiowóz> saveAll(final List<Radiowóz> listRadiowóz){
        return radiowózRepository.saveAll(listRadiowóz);
    }

    public void deleteRadiowózById(Long id){
        radiowózRepository.deleteById(id);
    }

    public Radiowóz editRadiowóz(int nr_rej, Radiowóz details){
        final Radiowóz radiowóz = radiowózRepository.findByNrRej(nr_rej)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono jednostki: " + nr_rej));

        if (details.getNr_rej() != null) {
            radiowóz.setNr_rej(details.getNr_rej());
        }

        if (details.getMarka() != null) {
            radiowóz.setMarka(details.getMarka());
        }

        if (details.getModel() != null) {
            radiowóz.setModel(details.getModel());
        }

        return radiowózRepository.save(radiowóz);
    }
}
