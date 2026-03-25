package com.example.policja.service;

import com.example.policja.model.Jednostka;
import com.example.policja.model.Sprawa;
import com.example.policja.repository.JednostkaRepoditory;
import com.example.policja.repository.SprawaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SprawaService {
    private final SprawaRepository sprawaRepository;

    public List<Sprawa> findAll() {
        return sprawaRepository.findAll();
    }

    public List<Sprawa> saveAll(final List<Sprawa> listSprawa){
        return sprawaRepository.saveAll(listSprawa);
    }

    public void deleteFpById(Long id){
        sprawaRepository.deleteById(id);
    }

    public Sprawa editSprawy(Long id, Sprawa details){
        final Sprawa sprawa = sprawaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Nie znaleziono Sprawy: " + id));

        if (details.getFp() != null) {
            sprawa.setFp(details.getFp());
        }

        if (details.getContent() != null) {
            sprawa.setContent(details.getContent());
        }

        if (details.getTitle() != null) {
            sprawa.setTitle(details.getTitle());
        }

        if (details.getImages() != null) {
            sprawa.setImages(details.getImages());
        }

        return sprawaRepository.save(sprawa);
    }
}
