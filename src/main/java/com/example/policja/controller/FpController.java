package com.example.policja.controller;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.service.FpService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedList;
import java.util.List;

@Controller
@RestController
@RequiredArgsConstructor
public class FpController {
    private final FpService fpService;

    @GetMapping("/api/fp")
    public List<Funkcjonariusze> GetAllFp(){
        return fpService.findAll();
    }

    @PostMapping("/api/fp/add")
    public List<Funkcjonariusze> saveAllFp(@RequestBody List<Funkcjonariusze> listfp){
        return fpService.saveAll(listfp);
    }

    @PutMapping("/api/fp/edit")
    public Funkcjonariusze editFp(@RequestParam int nr_odznaki, @RequestBody Funkcjonariusze details){
        return fpService.editFp(nr_odznaki, details);
    }

    @DeleteMapping("/api/fp/delete/{id}")
    public void deleteFp(@PathVariable Long id){
        fpService.deleteFpById(id);
    }
}