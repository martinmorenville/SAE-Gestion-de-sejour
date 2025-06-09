package com.example;

import java.io.IOException;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class Page1Controller {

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
        PlateformeSejour ps = new PlateformeSejour("IHM/res/" + cheminCSV.getText() + ".csv");
        String[][] contenuFichierCSV = ps.getAdolescents();
        ObservableList<ObservableList<String>> lignes = FXCollections.observableArrayList();
        fichierCSV.getItems().clear();
        for (String[] row : contenuFichierCSV) {
            ObservableList<String> ligne = FXCollections.observableArrayList(row);
            lignes.add(ligne);
        }
        fichierCSV.setItems(lignes);
    }
}
