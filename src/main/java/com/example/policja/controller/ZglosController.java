package com.example.policja.controller;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.model.Zgłoszenie;
import com.example.policja.service.FpService;
import com.example.policja.service.ZgłoszenieService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class ZglosController {
    private final ZgłoszenieService zgłoszenieService;

    @GetMapping("/api/zgloszenia")
    public List<Zgłoszenie> GetAllZgloszenia(){
        return zgłoszenieService.findAll();
    }

    @PostMapping("/api/zgloszenia/add")
    public List<Zgłoszenie> saveAllZgloszenia(@RequestBody List<Zgłoszenie> listZgłoszenie){
        return zgłoszenieService.saveAll(listZgłoszenie);
    }

    @PutMapping("/api/zgloszenia/edit")
    public Zgłoszenie editZgloszenie(@RequestParam Long id, @RequestBody Zgłoszenie details){
        return zgłoszenieService.editZgloszenie(id, details);
    }

    @DeleteMapping("/api/zgloszenia/delete/{id}")
    public void deleteZgloszenia(@PathVariable Long id){
        zgłoszenieService.deleteFpById(id);
    }
}
