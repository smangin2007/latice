package latice.application.javafx.controller;

import javafx.application.Platform;  
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import latice.application.javafx.util.MusicManager;
import javafx.event.EventHandler;
import javafx.event.ActionEvent;

public class MenuSceneController {

    private AudioClip buttonSound;
    
    private MediaPlayer mediaPlayer;

    @FXML
    public void initialize() {

        buttonSound = new AudioClip(
            getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
        );

        MusicManager.playMenuMusic();
    }
    
    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play(MusicManager.getSoundVolume());
        }
    }
    
    @FXML
    public void showSettings(ActionEvent event) throws IOException {
        playButtonSound();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/SettingsScene.fxml"));
        Parent root = loader.load();

        Stage settingsStage = new Stage();
        settingsStage.setTitle("Paramètres");
        settingsStage.setScene(new Scene(root, 400, 320));
        settingsStage.initOwner(((Node) event.getSource()).getScene().getWindow());
        settingsStage.setResizable(false);
        settingsStage.showAndWait();
    }

    @FXML
    public void startGame(ActionEvent event) throws IOException {

        playButtonSound();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ChoosePlayersScene.fxml"));
        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        double width = stage.getScene().getWidth();
        double height = stage.getScene().getHeight();

        Scene scene = new Scene(root, width, height);

        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
    

    @FXML
    void quitGame(ActionEvent event) {
        playButtonSound();
        PauseTransition pause = new PauseTransition(Duration.millis(200));
        pause.setOnFinished(new EventHandler<ActionEvent>() {
            @Override
            public void handle(ActionEvent event) {
                Platform.exit();
            }
        });
        pause.play();
    }

    @FXML
    public void showRules(ActionEvent event) throws IOException {
    	playButtonSound();
    	if (mediaPlayer != null) {
    	    mediaPlayer.stop();
    	}
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("/view/RuleScene.fxml")
        );

        Parent root = loader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        double width = stage.getScene().getWidth();
        double height = stage.getScene().getHeight();

        Scene scene = new Scene(root, width, height);

        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}