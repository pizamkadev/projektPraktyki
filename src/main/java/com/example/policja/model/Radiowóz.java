package com.example.policja.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
public class Radiowóz {
    @Id
    public String Nr_rej;
    public String Marka;
    public String Model;
    public LocalDateTime created;
}