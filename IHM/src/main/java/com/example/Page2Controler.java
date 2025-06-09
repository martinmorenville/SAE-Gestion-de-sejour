package com.example;

import java.io.IOException;
import javafx.fxml.FXML;

public class Page2Controler {

    @FXML
    private void onAccueilClicked() throws IOException {
        App.setRoot("page1");
    }

    @FXML
    private void onPreferencesClicked() throws IOException {
        App.setRoot("page3");
    }
}