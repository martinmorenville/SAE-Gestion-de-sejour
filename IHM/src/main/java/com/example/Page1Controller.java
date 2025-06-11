package com.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.CheckBox;
import javafx.scene.control.SelectionMode;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Page1Controller {

    public PlateformeSejour plateformeSejour = null;
    public Affectation affectation = null;
    public ObservableList<String> selection = null;
    public Adolescent[] listAdolescents = null;

    @FXML
    private CheckBox allergieOui, allergieNon, animalOui, animalNon, pairGenreF, pairGenreM, pairGenreOther, genreF, genreM, genreOther;

    @FXML
    private TextField cheminCSV;

    @FXML
    private TableView<ObservableList<String>> fichierCSV;
    @FXML
    private TableColumn<ObservableList<String>, String> colFORENAME;
    @FXML
    private TableColumn<ObservableList<String>, String> colNAME;
    @FXML
    private TableColumn<ObservableList<String>, String> colCOUNTRY;
    @FXML
    private TableColumn<ObservableList<String>, String> colBIRTH_DATE;
    @FXML
    private TableColumn<ObservableList<String>, String> colGUEST_ANIMAL_ALLERGY;
    @FXML
    private TableColumn<ObservableList<String>, String> colHOST_HAS_ANIMAL;
    @FXML
    private TableColumn<ObservableList<String>, String> colGUEST_FOOD_CONSTRAINT;
    @FXML
    private TableColumn<ObservableList<String>, String> colHOST_FOOD;
    @FXML
    private TableColumn<ObservableList<String>, String> colHOBBIES;
    @FXML
    private TableColumn<ObservableList<String>, String> colGENDER;
    @FXML
    private TableColumn<ObservableList<String>, String> colPAIR_GENDER;
    @FXML
    private TableColumn<ObservableList<String>, String> colHISTORY;


    @FXML
    private void onPreferencesClicked() throws IOException {
        FXMLLoader loader = App.setRoot("page3");
        Page3Controller page3Controller = loader.getController();
        page3Controller.setMyObject(this.affectation, this.listAdolescents, this.plateformeSejour);
    }

    @FXML
    public void initialize() {
        fichierCSV.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        colFORENAME.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(0)));
        colNAME.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(1)));
        colCOUNTRY.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(2)));
        colBIRTH_DATE.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(3)));
        colGUEST_ANIMAL_ALLERGY.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(4)));
        colHOST_HAS_ANIMAL.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(5)));
        colGUEST_FOOD_CONSTRAINT.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(6)));
        colHOST_FOOD.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(7)));
        colHOBBIES.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(8)));
        colGENDER.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(9)));
        colPAIR_GENDER.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(10)));
        colHISTORY.setCellValueFactory(data -> new ReadOnlyStringWrapper(data.getValue().get(11)));
    }

    @FXML
    private void ouvertureCSV() throws IOException {
        if(this.plateformeSejour == null) {
            this.plateformeSejour = new PlateformeSejour("IHM/res/" + cheminCSV.getText() + ".csv");
        }
        String[][] contenuFichierCSV = this.plateformeSejour.getAdolescents();
        ObservableList<ObservableList<String>> lignes = FXCollections.observableArrayList();
        fichierCSV.getItems().clear();
        for (String[] row : contenuFichierCSV) {
            ObservableList<String> ligne = FXCollections.observableArrayList(row);
            lignes.add(ligne);
        }
        fichierCSV.setItems(lignes);

        if(this.listAdolescents == null) {
            String forename, name, country, gender;
            LocalDate date;
            this.listAdolescents = new Adolescent[fichierCSV.getItems().size()];
            Map<Critere, String> map;
            System.out.println("nouveau listAdolescent");
            for(int i=0; i<fichierCSV.getItems().size(); i++) {
                forename = fichierCSV.getItems().get(i).get(0);
                name = fichierCSV.getItems().get(i).get(1);
                country = fichierCSV.getItems().get(i).get(2);
                gender = fichierCSV.getItems().get(i).get(9);
                date = LocalDate.of(Integer.valueOf(fichierCSV.getItems().get(i).get(3).substring(0, 4)),
                                    Integer.valueOf(fichierCSV.getItems().get(i).get(3).substring(5, 7)),
                                    Integer.valueOf(fichierCSV.getItems().get(i).get(3).substring(8, 10)));
                map = new HashMap<Critere, String>();
                map.put(Critere.BIRTH_DATE, fichierCSV.getItems().get(i).get(3));
                map.put(Critere.GUEST_ANIMAL_ALLERGY, fichierCSV.getItems().get(i).get(4));
                map.put(Critere.HOST_HAS_ANIMAL, fichierCSV.getItems().get(i).get(5));
                map.put(Critere.GUEST_FOOD_CONSTRAINT, fichierCSV.getItems().get(i).get(6));
                map.put(Critere.HOST_FOOD, fichierCSV.getItems().get(i).get(7));
                map.put(Critere.HOBBIES, fichierCSV.getItems().get(i).get(8));
                map.put(Critere.GENDER, fichierCSV.getItems().get(i).get(9));
                map.put(Critere.PAIR_GENDER, fichierCSV.getItems().get(i).get(10));
                map.put(Critere.HISTORY, fichierCSV.getItems().get(i).get(11));
                this.listAdolescents[i] = new Adolescent(forename, name, date, gender, country, map);
            }
        }
    }

    @FXML
    private void appariementAutomatique() throws IOException {
        this.affectation = new Affectation();
        this.affectation.affectationAutomatique(this.listAdolescents);
    }

    @FXML
    private void rechercheAppariement() throws IOException {
        ObservableList<ObservableList<String>> selectedObject = fichierCSV.getSelectionModel().getSelectedItems();

        if (selectedObject.size() == 1) {
            FXMLLoader loader = App.setRoot("page2");
            Page2Controller page2Controller = loader.getController();
            page2Controller.setMyObject(selectedObject.get(0), this.affectation, this.listAdolescents, this.plateformeSejour);
        }
    }
    
    @FXML
    private void suppressionAppariement() throws IOException {
        ObservableList<ObservableList<String>> selectedObject = fichierCSV.getSelectionModel().getSelectedItems();

        if(selectedObject.size() == 1) {
            int i = 0;
            while(i<this.listAdolescents.length && !this.listAdolescents[i].equals(selectedObject.get(0).get(0), selectedObject.get(0).get(1))) {
                i++;
            }
            Adolescent a1 = this.listAdolescents[i];
            Adolescent a2 = this.affectation.getAppariement(a1);
            if(a2 != null) {
                this.affectation.plateforme_Affectation.remove(a1);
                this.affectation.plateforme_Affectation.remove(a2);
            }
        }
    }

    @FXML
    private void forcageAppariement() throws IOException, InterruptedException {
        ObservableList<ObservableList<String>> selectedObject = fichierCSV.getSelectionModel().getSelectedItems();
        if(selectedObject.size() == 2) {
            int i = 0;
            while(i<this.listAdolescents.length && !this.listAdolescents[i].equals(selectedObject.get(0).get(0), selectedObject.get(0).get(1))) {
                i++;
            }
            Adolescent a1 = listAdolescents[i];
            i = 0;
            while(i<this.listAdolescents.length && !this.listAdolescents[i].equals(selectedObject.get(1).get(0), selectedObject.get(1).get(1))) {
                i++;
            }
            Adolescent a2 = listAdolescents[i];
            Adolescent a1Appariement = this.affectation.getAppariement(a1);
            Adolescent a2Appariement = this.affectation.getAppariement(a2);
            this.affectation.plateforme_Affectation.remove(a1);
            this.affectation.plateforme_Affectation.remove(a2);
            if(a1Appariement != null) {
                this.affectation.plateforme_Affectation.remove(a1Appariement);
            }
            if(a2Appariement != null) {
                this.affectation.plateforme_Affectation.remove(a2Appariement);
            }
            this.affectation.plateforme_Affectation.put(a1, a2);
            this.affectation.plateforme_Affectation.put(a2, a1);
        }
    }

    @FXML
    private void suppressionAdolescent() throws IOException {
        ObservableList<ObservableList<String>> selectedObject = fichierCSV.getSelectionModel().getSelectedItems();
        if(selectedObject.size() == 1) {
            int n = 0;
            while(n<this.listAdolescents.length && !this.listAdolescents[n].equals(selectedObject.get(0).get(0), selectedObject.get(0).get(1))) {
                n++;
            }
            Adolescent a1 = listAdolescents[n];
            Adolescent a2 = this.affectation.getAppariement(a1);
            if(a2 != null) {
                this.affectation.plateforme_Affectation.remove(a1);
                this.affectation.plateforme_Affectation.remove(a2);
            }
            fichierCSV.getItems().remove(selectedObject.get(0));
            File f = new File("IHM/res/" + cheminCSV.getText() + ".csv");
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(f))) {
                bw.write("FORENAME/NAME/COUNTRY/BIRTH_DATE/GUEST_ANIMAL_ALLERGY/HOST_HAS_ANIMAL/GUEST_FOOD_CONSTRAINT/HOST_FOOD/HOBBIES/GENDER/PAIR_GENDER/HISTORY\n");
                String chaine;
                for(int i=0; i<fichierCSV.getItems().size(); i++) {
                    chaine = fichierCSV.getItems().get(i).get(0);
                    for(int j=1; j<fichierCSV.getItems().get(i).size(); j++) {
                        chaine += '/' + fichierCSV.getItems().get(i).get(j);
                    }
                    bw.write(chaine + "\n");
                }
                f.createNewFile();
            } catch (IOException e) {
                System.err.println("IO failure");
                e.printStackTrace();
            }
        }
    }

    @FXML
    private void appliquerFiltre() throws IOException {
        String[][] contenuFichierCSV = this.plateformeSejour.getAdolescents();
        ObservableList<ObservableList<String>> lignes = FXCollections.observableArrayList();
        for (String[] row : contenuFichierCSV) {
            ObservableList<String> ligne = FXCollections.observableArrayList(row);
            lignes.add(ligne);
        }

        ObservableList<ObservableList<String>> lignesFiltre = FXCollections.observableArrayList();
        boolean aAjouter;

        for (ObservableList<String> ligne : lignes) {
            aAjouter = true;

            // --- FILTRE ALLERGIE ---
            if (allergieOui.isSelected() || allergieNon.isSelected()) {
                String valeur = ligne.get(4);
                boolean allergieOK = false;

                if (allergieOui.isSelected() && valeur.equals("oui")) allergieOK = true;
                if (allergieNon.isSelected() && valeur.equals("non")) allergieOK = true;

                if (!allergieOK) aAjouter = false;
            }

            // --- FILTRE ANIMAL ---
            if (animalOui.isSelected() || animalNon.isSelected()) {
                String valeur = ligne.get(5);
                boolean animalOK = false;

                if (animalOui.isSelected() && valeur.equals("oui")) animalOK = true;
                if (animalNon.isSelected() && valeur.equals("non")) animalOK = true;

                if (!animalOK) aAjouter = false;
            }

            // --- FILTRE GENRE ---
            if (genreF.isSelected() || genreM.isSelected() || genreOther.isSelected()) {
                String valeur = ligne.get(9);
                boolean genreOK = false;

                if (genreF.isSelected() && valeur.equals("femme")) genreOK = true;
                if (genreM.isSelected() && valeur.equals("homme")) genreOK = true;
                if (genreOther.isSelected() && valeur.equals("other")) genreOK = true;

                if (!genreOK) aAjouter = false;
            }

            // --- FILTRE PAIR GENRE ---
            if (pairGenreF.isSelected() || pairGenreM.isSelected() || pairGenreOther.isSelected()) {
                String valeur = ligne.get(10);
                boolean pairGenreOK = false;

                if (pairGenreF.isSelected() && valeur.equals("femme")) pairGenreOK = true;
                if (pairGenreM.isSelected() && valeur.equals("homme")) pairGenreOK = true;
                if (pairGenreOther.isSelected() && valeur.equals("other")) pairGenreOK = true;

                if (!pairGenreOK) aAjouter = false;
            }

            // Ajout si tous les filtres sont validés
            if (aAjouter) {
                lignesFiltre.add(ligne);
            }
        }
        
        fichierCSV.getItems().clear();
        fichierCSV.setItems(lignesFiltre);
    }

    public void setMyObject(Affectation affectation, Adolescent[] listAdolescents) {
        this.affectation = affectation;
        this.listAdolescents = listAdolescents;
        cheminCSV.setText(PlateformeSejour.chemin.substring(8, PlateformeSejour.chemin.length()-4));
        try {
            ouvertureCSV();
        } catch(IOException e) {
            System.out.println("IOException " + e);
        }
    }

    @FXML
    private TextField rechercheAdo;

    @FXML
    private void rechercheAdolescent() {
        String recherche = rechercheAdo.getText().toLowerCase();
        if (plateformeSejour == null) return;

        String[][] contenuFichierCSV = plateformeSejour.getAdolescents();
        ObservableList<ObservableList<String>> lignesFiltre = FXCollections.observableArrayList();

        for (String[] row : contenuFichierCSV) {
            String prenom = row[0].toLowerCase();
            String nom = row[1].toLowerCase();
            if (prenom.contains(recherche) || nom.contains(recherche)) {
                lignesFiltre.add(FXCollections.observableArrayList(row));
            }
        }

        fichierCSV.getItems().setAll(lignesFiltre);
    }
}
