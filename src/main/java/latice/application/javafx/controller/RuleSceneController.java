package latice.application.javafx.controller;

import java.io.IOException; 

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import latice.application.javafx.util.MusicManager;

public class RuleSceneController {

    private AudioClip buttonSound;

    @FXML
    public void initialize() {
        buttonSound = new AudioClip(
            getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
        );
    }

    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play(MusicManager.getSoundVolume());
        }
    }
    
    private boolean openedAsModal = false;

    public void setOpenedAsModal(boolean openedAsModal) {
        this.openedAsModal = openedAsModal;
    }

    @FXML
    public void handleBack(ActionEvent event) throws IOException {
        playButtonSound();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        if (openedAsModal) {
            stage.close();
            return;
        }

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/MenuScene.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, stage.getScene().getWidth(), stage.getScene().getHeight());

        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}