package com.example;

import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

/**
 * Énumération des différents critères utilisés pour évaluer l'affinité entre adolescents.
 * @version 1.0
 * @since 2025
 */
public enum Critere {
    BIRTH_DATE('d'),
    GUEST_ANIMAL_ALLERGY('b'),
    HOST_HAS_ANIMAL('b'),
    GUEST_FOOD_CONSTRAINT('t'),
    HOST_FOOD('t'),
    HOBBIES('t'),
    GENDER('t'),
    PAIR_GENDER('t'),
    HISTORY('t');

    private char type;

    /**
     * Constructeur de l’énumération Critere.
     * @param type Type associé au critère
     */
    private Critere(char type) {
        this.type = type;
    }

    //Renvoie le type associé au critère.
    private char getType() {
        return this.type;
    }

/**
 * Sérialise l'objet courant (instance de Critere) dans un fichier.
 * Le fichier de sortie est situé dans le répertoire "../src/SAE202" et est nommé "Critere.java".
 */
    public void serialisation() {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("../res/Object/Critere.java")))) {
            oos.writeObject(this);
        } catch(Exception e) {e.printStackTrace();}
    }
}
