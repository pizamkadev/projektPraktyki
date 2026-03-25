package com.example.policja.controller;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.model.Sprawa;
import com.example.policja.service.SprawaService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class SprawaController {
    private final SprawaService sprawaService;

    @GetMapping("/api/sprawa")
    public List<Sprawa> GetAllSprawy(){
        return sprawaService.findAll();
    }

    @PostMapping("/api/sprawa/add")
    public List<Sprawa> saveAllSprawy(@RequestBody List<Sprawa> listSpraw){
        return sprawaService.saveAll(listSpraw);
    }

    @PutMapping("/api/sprawa/edit")
    public Sprawa editSprawy(@RequestParam Long id, @RequestBody Sprawa details){
        return sprawaService.editSprawy(id, details);
    }

    @DeleteMapping("/api/sprawa/delete/{id}")
    public void deleteSprawy(@PathVariable Long id){
        sprawaService.deleteFpById(id);
    }
}