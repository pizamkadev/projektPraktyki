package com.example.policja.service;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.model.Jednostka;
import com.example.policja.repository.FpRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FpService {

    private final FpRepository fpRepository;

    public List<Funkcjonariusze> findAll() {
        return fpRepository.findAll();
    }

    public List<Funkcjonariusze> saveAll(final List<Funkcjonariusze> listfp){
        return fpRepository.saveAll(listfp);
    }

    public void deleteFpById(Long id){
        fpRepository.deleteById(id);
    }

    public Funkcjonariusze editFp(int nr_odznaki, Funkcjonariusze details){
        final Funkcjonariusze funkcjonariusz = fpRepository.findByNrOdznaki(nr_odznaki)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono funkcjonariusza: " + nr_odznaki));

        if (details.getImie() != null) {
            funkcjonariusz.setImie(details.getImie());
        }

        if (details.getNazwisko() != null) {
            funkcjonariusz.setNazwisko(details.getNazwisko());
        }

        if (details.getDob() != null) {
            funkcjonariusz.setDob(details.getDob());
        }

        if (details.getNr_odznaki() > 0) {
            funkcjonariusz.setNr_odznaki(details.getNr_odznaki());
        }

        return fpRepository.save(funkcjonariusz);
    }
}