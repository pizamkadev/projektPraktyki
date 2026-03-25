package com.example.policja.repository;

import com.example.policja.model.Sprawa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SprawaRepository extends JpaRepository<Sprawa, Long> {
}
