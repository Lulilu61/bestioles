package org.sdvm1.bestioles.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

@Entity
public class Animal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 1)
    private Sex sex;

    @Column(length = 50)
    private String color;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Species species;

    private LocalDate vaccine;

    protected  Animal(){}

    public  Animal(String name, Sex sex, String color, Species species){
        this.name=name;
        this.sex=sex;
        this.color=color;
        this.species=species;
    }

    public Integer getId() { return id; }
    public String getName() { return name; }
    public Sex getSex() { return sex; }
    public String getColor() { return color; }
    public Species getSpecies() { return species; }
    public LocalDate getVaccine() { return vaccine; }

    @Override
    public String toString() {
        return "Animal{id=" + id + ", name='" + name + "'}";
    }

    public void modifier(String name, Sex sex, String color, Species species) {
        this.name = name;
        this.sex = sex;
        this.color = color;
        this.species = species;
    }
}
