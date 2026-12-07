package org.sdvm1.bestioles.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.util.AbstractSet;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Person {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "firstname", nullable = false, length = 50)
    private String firstName;

    @Column(name = "lastname", nullable = false, length = 50)
    private String lastName;

    private Integer age;

    @Column(nullable = false, length = 50, unique = true)
    private String login;

    @JsonIgnore
    @Column(name = "mdp", nullable = false, length = 100)
    private String password;

    @Column(nullable = false)
    private boolean active = true;

    @ManyToMany
    private Set<Animal> animals = new HashSet<>();

    protected Person(){}

    public  Person(String firstName,String lastName, Integer age, String login, String password){
        this.firstName = firstName;
        this.lastName=lastName;
        this.age=age;
        this.login=login;
        this.password=password;
    }

    public Integer getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public Integer getAge() { return age; }
    public String getLogin() { return login; }
    public boolean isActive() { return active; }
    public Set<Animal> getAnimals() { return animals; }

    @Override
    public String toString() {
        return "Person{id=" + id + ", firstName='" + firstName + "', lastName='" + lastName + "'}";
    }
    
}
