package com.example.policja.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;
import org.springframework.core.SpringVersion;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Jednostka {
    @Id
    private BigInteger nr_jed;
    private BigInteger fp;
    private String nr_rej;
    private LocalDateTime created;
}
