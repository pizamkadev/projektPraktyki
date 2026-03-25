package com.example.policja.repository;

import com.example.policja.model.Jednostka;
import com.example.policja.model.Radiowóz;
import com.example.policja.model.Sprawa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RadiowózRepository extends JpaRepository<Radiowóz, Long> {
    Optional<Radiowóz> findByNrRej(int nr_rej);
}
