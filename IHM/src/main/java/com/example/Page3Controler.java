package com.example;

import java.io.IOException;
import javafx.fxml.FXML;

public class Page3Controler {

    @FXML
    private void onAccueilClicked() throws IOException {
        App.setRoot("page1");
    }
}
