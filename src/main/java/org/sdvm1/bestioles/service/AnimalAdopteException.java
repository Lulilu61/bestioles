package org.sdvm1.bestioles.service;

public class AnimalAdopteException extends RuntimeException {

    public AnimalAdopteException(String nom) {
        super("L'animal " + nom + " a au moins un propriétaire : il ne peut pas être supprimé");
    }

}