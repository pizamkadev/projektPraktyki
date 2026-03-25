package com.example.policja.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.math.BigInteger;
import java.sql.Blob;
import java.time.LocalDateTime;

@Entity
@Setter
@Getter
public class Sprawa {
    @Id
    private BigInteger id;
    private String title;
    private String content;
    private Blob Images;
    private BigInteger Fp;
    private LocalDateTime created;
}