package org.sdvm1.bestioles.model;

import jakarta.persistence.*;

@Entity
public class Species {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 50)
    private String commonName;

    @Column(nullable = false, length = 200)
    private String latinName;

    protected  Species(){
    }

    public  Species(String commonName, String latinName){
        this.commonName = commonName;
        this.latinName = latinName;
    }

    public Integer getId() {
        return id;
    }

    public String getCommonName(){
        return commonName;
    }

    public String getLatinName(){
        return latinName;
    }

    @Override
    public String toString(){
        return  "Species{id=" + id + ", commonName ='" + commonName +"'}";
    }
}
