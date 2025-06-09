package com.example;

import java.io.IOException;
import javafx.fxml.FXML;

public class Page1Controler {

    @FXML
    private void onPreferencesClicked() throws IOException {
        App.setRoot("page3");
    }
}
