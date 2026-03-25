CREATE TABLE Funkcjonariusze(
    Id bigint AUTO_INCREMENT PRIMARY key,
    Imie varchar(255),
    Nazwisko varchar(255),
    DOB date,
    Nr_odznaki int
);

CREATE TABLE Cases(
    Id bigint AUTO_INCREMENT PRIMARY key,
    Title varchar(255),
    Content varchar(255),
    Images blob,
    Fp bigint,
    crated timestamp
);

CREATE TABLE Jednostka(
    Nr_jed bigint not null UNIQUE,
    Fp bigint,
    Nr_rej varchar(255),
    crated timestamp
);

CREATE TABLE Zgloszenia(
    Id bigint AUTO_INCREMENT PRIMARY key,
    Title varchar(255),
    Content varchar(255),
    Jedn varchar(255),
    crated timestamp
);

CREATE TABLE Radiowoz(
    Nr_Rej varchar(255) not null UNIQUE,
    Marka varchar(255),
    Model varchar(255),
    crated timestamp
);