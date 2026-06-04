package latice.application.javafx.controller;

import java.io.IOException;  
import java.util.ArrayList;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import latice.application.javafx.util.MusicManager;
import javafx.scene.media.AudioClip;

public class PlayerNamesController {

    @FXML
    private VBox fieldsBox;

    private int nbPlayers;
    private final List<TextField> nameFields = new ArrayList<>();

    private AudioClip buttonSound;
    
    @FXML
    public void initialize() {
        MusicManager.playMenuMusic();
        buttonSound = new AudioClip(
                getClass().getResource("/sounds/ButtonSound.wav")
                    .toExternalForm()
            );
        }

        private void playButtonSound() {
            if (buttonSound != null) {
                buttonSound.play();
            }
    }
    
    public void setNbPlayers(int nbPlayers) {
        this.nbPlayers = nbPlayers;

        fieldsBox.getChildren().clear();
        nameFields.clear();

        for (int i = 1; i <= nbPlayers; i++) {
            TextField textField = new TextField();
            textField.setPromptText("Nom du joueur " + i);
            textField.setMaxWidth(300);
            
            textField.getStyleClass().add("player-name-field");
            nameFields.add(textField);
            fieldsBox.getChildren().add(textField);
        }
    }

    @FXML
    public void startGame(ActionEvent event) throws IOException {
    			playButtonSound();
        List<String> playerNames = new ArrayList<>();

        for (int i = 0; i < nameFields.size(); i++) {
            String name = nameFields.get(i).getText().trim();

            if (name.length() > 12) {
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Erreur");
                alert.setHeaderText(null);
                alert.setContentText("Le nom d'un joueur ne peut pas dépasser 12 caractères.");
                alert.showAndWait();
                return;
            }
            if (name.isEmpty()) {
                name = "Joueur " + (i + 1);
            }
            playerNames.add(name);
        }
        MusicManager.stopMenuMusic();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/GameScene.fxml"));
        Parent root = loader.load();

        GameSceneController controller = loader.getController();
        controller.startGameWithPlayers(playerNames);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        double width = stage.getScene().getWidth();
        double height = stage.getScene().getHeight();
        
        Scene scene = new Scene(root, width, height);
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}