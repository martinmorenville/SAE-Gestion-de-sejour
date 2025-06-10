package com.example;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Page1Controller {

    public PlateformeSejour plateformeSejour;
    public Affectation affectation;
    public ObservableList<String> selection;
    public Adolescent[] listAdolescents;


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
        App.setRoot("page3");
    }

    @FXML
    public void initialize() {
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
        this.plateformeSejour = new PlateformeSejour("IHM/res/" + cheminCSV.getText() + ".csv");
        String[][] contenuFichierCSV = this.plateformeSejour.getAdolescents();
        ObservableList<ObservableList<String>> lignes = FXCollections.observableArrayList();
        fichierCSV.getItems().clear();
        for (String[] row : contenuFichierCSV) {
            ObservableList<String> ligne = FXCollections.observableArrayList(row);
            lignes.add(ligne);
        }
        fichierCSV.setItems(lignes);
    }
    
    @FXML
    private void appariementAutomatique() throws IOException {
        String forename, name, country, gender;
        LocalDate date;
        Adolescent[] listAdolescents = new Adolescent[fichierCSV.getItems().size()];
        Map<Critere, String> map;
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
            listAdolescents[i] = new Adolescent(forename, name, date, gender, country, map);
        }
        this.listAdolescents = listAdolescents;
        affectation = new Affectation();
        affectation.affectationAutomatique(listAdolescents);
        System.out.println("\n\n\n");
        for(Adolescent a : listAdolescents) {
            System.out.println(a.getPrenom() + " " + a.getNom());
            if(affectation.plateforme_Affectation.containsKey(a)) {
                System.out.println(affectation.plateforme_Affectation.get(a).getPrenom() + " " + affectation.plateforme_Affectation.get(a).getNom());
            }
            System.out.println();
        }
    }

    @FXML
    private void rechercheAppariement() throws IOException {
        ObservableList<String> selectedObject = fichierCSV.getSelectionModel().getSelectedItem();

        if (selectedObject != null) {
            FXMLLoader loader = App.setRoot("page2");
            Page2Controller page2Controller = loader.getController();
            page2Controller.setMyObject(selectedObject, this.affectation, this.listAdolescents);
        }
    }    
}
