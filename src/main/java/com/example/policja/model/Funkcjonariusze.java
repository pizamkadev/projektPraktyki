package com.example.policja.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.math.BigInteger;
import java.util.Date;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Funkcjonariusze {
    @Id
    private BigInteger id;
    private String imie;
    private String nazwisko;
    private Date dob;
    private long pesel;
    private int nr_odznaki;
}
