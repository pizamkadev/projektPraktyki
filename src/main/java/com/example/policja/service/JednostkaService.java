package com.example.policja.service;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.model.Jednostka;
import com.example.policja.repository.FpRepository;
import com.example.policja.repository.JednostkaRepoditory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JednostkaService {
    private final JednostkaRepoditory jednostkaRepoditory;

    public List<Jednostka> findAll() {
        return jednostkaRepoditory.findAll();
    }

    public List<Jednostka> saveAll(final List<Jednostka> listJednostek){
        return jednostkaRepoditory.saveAll(listJednostek);
    }

    public void deleteFpById(Long id){
        jednostkaRepoditory.deleteById(id);
    }

    public Jednostka editJednostka(int nr_jed, Jednostka details){
        final Jednostka jednostka = jednostkaRepoditory.findByNrJed(nr_jed)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono jednostki: " + nr_jed));

        if (details.getFp() != null) {
            jednostka.setFp(details.getFp());
        }

        if (details.getNr_jed() != null) {
            jednostka.setNr_jed(details.getNr_jed());
        }

        if (details.getNr_rej() != null) {
            jednostka.setNr_rej(details.getNr_rej());
        }

        return jednostkaRepoditory.save(jednostka);
    }
}