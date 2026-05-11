package latice.application.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.layout.AnchorPane;

public class GameSceneController {

    @FXML
    private AnchorPane root;

    @FXML
    public void initialize() {
        System.out.println("Game screen loaded");
    }
}