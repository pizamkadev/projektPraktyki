package com.example.policja.service;

import com.example.policja.model.Sprawa;
import com.example.policja.model.Zgłoszenie;
import com.example.policja.repository.SprawaRepository;
import com.example.policja.repository.ZgłoszenieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ZgłoszenieService {
    private final ZgłoszenieRepository zgłoszenieRepository;

    public List<Zgłoszenie> findAll() {
        return zgłoszenieRepository.findAll();
    }

    public List<Zgłoszenie> saveAll(final List<Zgłoszenie> listZgłoszenie){
        return zgłoszenieRepository.saveAll(listZgłoszenie);
    }

    public void deleteFpById(Long id){
        zgłoszenieRepository.deleteById(id);
    }

    public Zgłoszenie editZgloszenie(Long id, Zgłoszenie details){
        final Zgłoszenie zgłoszenie = zgłoszenieRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono Sprawy: " + id));

        if (details.getJednostka() != null) {
            zgłoszenie.setJednostka(details.getJednostka());
        }

        if (details.getContent() != null) {
            zgłoszenie.setContent(details.getContent());
        }

        if (details.getTitle() != null) {
            zgłoszenie.setTitle(details.getTitle());
        }

        return zgłoszenieRepository.save(zgłoszenie);
    }
}
