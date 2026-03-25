package com.example.policja.repository;

import com.example.policja.model.Funkcjonariusze;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FpRepository extends JpaRepository<Funkcjonariusze, Long> {
    Optional<Funkcjonariusze> findByNrOdznaki(int nr_odznaki);
}