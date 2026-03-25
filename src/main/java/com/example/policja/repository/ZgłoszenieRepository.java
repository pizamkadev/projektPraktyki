package com.example.policja.repository;

import com.example.policja.model.Zgłoszenie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ZgłoszenieRepository extends JpaRepository<Zgłoszenie, Long> {
}
