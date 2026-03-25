package com.example.policja.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.math.BigInteger;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Zgłoszenie {
    @Id
    public BigInteger id;
    public String title;
    public String content;
    public String jednostka;
    public LocalDateTime created;
}