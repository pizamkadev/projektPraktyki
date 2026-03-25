package com.example.policja.repository;

import com.example.policja.model.Funkcjonariusze;
import com.example.policja.model.Jednostka;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface JednostkaRepoditory extends JpaRepository<Jednostka, Long> {
    Optional<Jednostka> findByNrJed(int nr_jed);
}
