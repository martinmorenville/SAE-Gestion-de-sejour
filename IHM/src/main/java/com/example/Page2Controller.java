package com.example;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class Page2Controller {

    @FXML
    private Label nomPrenom1;
    @FXML
    private Label gender1;
    @FXML
    private Label country1;
    @FXML
    private Label hobbies1;
    @FXML
    private Label birth_date1;
    @FXML
    private Label pair_gender1;
    @FXML
    private Label guest_animal_allergy1;
    @FXML
    private Label host_has_animal1;
    @FXML
    private Label guest_food_constraint1;
    @FXML
    private Label host_food1;
    @FXML
    private Label history1;

    private ObservableList<String> ligne;
    private Affectation affectation;

    public void setMyObject(ObservableList<String> ligne, Affectation affectation) {
        this.affectation = affectation;
        this.ligne = ligne;
        nomPrenom1.setText(this.ligne.get(1) + " " + this.ligne.get(0));
        gender1.setText("Gender: " + this.ligne.get(9));
        country1.setText("Country: " + this.ligne.get(2));
        hobbies1.setText("Hobbies: " + this.ligne.get(8));
        birth_date1.setText("Birth date: " + this.ligne.get(3));
        pair_gender1.setText("Pair gender: " + this.ligne.get(10));
        guest_animal_allergy1.setText("Guest animal allergy: " + this.ligne.get(4));
        host_has_animal1.setText("Host has animal: " + this.ligne.get(5));
        guest_food_constraint1.setText("Guest food constraint: " + this.ligne.get(6));
        host_food1.setText("Host food: " + this.ligne.get(7));
        history1.setText("History: " + this.ligne.get(11));
        Map<Critere, String> critere = new HashMap<Critere, String>();
        critere.put(Critere.BIRTH_DATE, this.ligne.get(3));
        critere.put(Critere.GUEST_ANIMAL_ALLERGY, this.ligne.get(4));
        critere.put(Critere.HOST_HAS_ANIMAL, this.ligne.get(5));
        critere.put(Critere.GUEST_FOOD_CONSTRAINT, this.ligne.get(6));
        critere.put(Critere.HOST_FOOD, this.ligne.get(7));
        critere.put(Critere.HOBBIES, this.ligne.get(8));
        critere.put(Critere.GENDER, this.ligne.get(9));
        critere.put(Critere.PAIR_GENDER, this.ligne.get(10));
        critere.put(Critere.HISTORY, this.ligne.get(11));
        Adolescent a1 = new Adolescent(this.ligne.get(0),
                                      this.ligne.get(1), 
                                    LocalDate.of(Integer.valueOf(this.ligne.get(3).substring(0, 4)),
                                                 Integer.valueOf(this.ligne.get(3).substring(5, 7)),
                                                 Integer.valueOf(this.ligne.get(3).substring(8, 10))),
                                      this.ligne.get(9),
                                      this.ligne.get(2),
                                      critere);
        if(this.affectation != null) {
            Adolescent a2 = affectation.getAppariement(a1);
            if(a2 != null) {
                nomPrenom1.setText(a2.getNom() + " " + a2.getPrenom());
                gender1.setText("Gender: " + a2.getGenre());
                country1.setText("Country: " + a2.getPays());
                hobbies1.setText("Hobbies: " + a2.getCritere().get(Critere.HOBBIES));
                birth_date1.setText("Birth date: " + a2.getDateNaissance());
                pair_gender1.setText("Pair gender: " + a2.getCritere().get(Critere.PAIR_GENDER));
                guest_animal_allergy1.setText("Guest animal allergy: " + a2.getCritere().get(Critere.GUEST_ANIMAL_ALLERGY));
                host_has_animal1.setText("Host has animal: " + a2.getCritere().get(Critere.HOST_HAS_ANIMAL));
                guest_food_constraint1.setText("Guest food constraint: " + a2.getCritere().get(Critere.GUEST_FOOD_CONSTRAINT));
                host_food1.setText("Host food: " + a2.getCritere().get(Critere.HOST_FOOD));
                history1.setText("History: " + a2.getCritere().get(Critere.HISTORY));
            }
        }
    }

    @FXML
    private void onAccueilClicked() throws IOException {
        App.setRoot("page1");
    }

    @FXML
    private void onPreferencesClicked() throws IOException {
        App.setRoot("page3");
    }
}