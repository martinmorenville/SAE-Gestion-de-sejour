package com.example;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
 


/**
 * Classe d’affectation d’adolescents à une plateforme.
 * @version 1.0
 * @since 2025
 */
public class Affectation implements Serializable {
    //info pour l'import du fichier CSV

    //tableaux d'ado pour les affectation
    public ArrayList<Adolescent> plateforme_Affectation;
    
    /**
     * Constructeur par défaut de la classe Affectation.
     * Initialise la liste des adolescents affectés.
     */
    public Affectation() {
        this.plateforme_Affectation = new ArrayList<Adolescent>();
    }

    /**
     * Sérialise l'objet courant (instance de Affectation) dans un fichier.
     * Le fichier de sortie est situé dans le répertoire "../src/SAE202" et est nommé "Affectation.java".
     */


    public void serialisation() {
        try(ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(new File("../res/Object/Affectation.java")))) {
            oos.writeObject(this);
        } catch(Exception e) {e.printStackTrace();}
    }
}