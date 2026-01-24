package org.example;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class HelloController {

    @FXML
    Label welcomeLabel;

    public void btnClick(ActionEvent actionEvent) {
        welcomeLabel.setText("Welcome to JavaFX");
    }
}
