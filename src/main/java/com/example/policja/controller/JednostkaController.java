package com.example.policja.controller;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.model.Jednostka;
import com.example.policja.service.FpService;
import com.example.policja.service.JednostkaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RestController
@RequiredArgsConstructor
public class JednostkaController {
    private final JednostkaService jednostkaService;

    @GetMapping("/api/jednostka")
    public List<Jednostka> GetAllJednostka(){
        return jednostkaService.findAll();
    }

    @PostMapping("/api/jednostka/add")
    public List<Jednostka> saveAllJednostka(@RequestBody List<Jednostka> listJednostek){
        return jednostkaService.saveAll(listJednostek);
    }

    @PutMapping("/api/jednostka/edit")
    public Jednostka editJednostka(@RequestParam int nr_jed, @RequestBody Jednostka details){
        return jednostkaService.editJednostka(nr_jed, details);
    }

    @DeleteMapping("/api/jednostka/delete/{id}")
    public void deleteJednostka(@PathVariable Long id){
        jednostkaService.deleteFpById(id);
    }
}
