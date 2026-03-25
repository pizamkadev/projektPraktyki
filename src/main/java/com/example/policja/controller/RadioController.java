package com.example.policja.controller;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.model.Radiowóz;
import com.example.policja.service.FpService;
import com.example.policja.service.RadiowózService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class RadioController {
    private final RadiowózService radiowózService;

    @GetMapping("/api/radiowóz")
    public List<Radiowóz> GetAllRadiowóz(){
        return radiowózService.findAll();
    }

    @PostMapping("/api/radiowóz/add")
    public List<Radiowóz> saveAllRadiowóz(@RequestBody List<Radiowóz> listRadiowóz){
        return radiowózService.saveAll(listRadiowóz);
    }

    @PutMapping("/api/radiowóz/edit")
    public Radiowóz editRadiowóz(@RequestParam int nr_rej, @RequestBody Radiowóz details){
        return radiowózService.editRadiowóz(nr_rej, details);
    }

    @DeleteMapping("/api/radiowóz/delete/{id}")
    public void deleteRadiowóz(@PathVariable Long id){
        radiowózService.deleteRadiowózById(id);
    }
}