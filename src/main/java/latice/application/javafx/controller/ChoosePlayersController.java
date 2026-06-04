package latice.application.javafx.controller;

import java.io.IOException; 

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import latice.application.javafx.util.MusicManager;
import javafx.fxml.FXML;
import javafx.scene.media.AudioClip;

public class ChoosePlayersController {
	
	 private AudioClip buttonSound;
	
	@FXML
	public void initialize() {
	    MusicManager.playMenuMusic();
        buttonSound = new AudioClip(
                getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
            );
	}
	
    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play(MusicManager.getSoundVolume());
        }
    }

    public void chooseTwoPlayers(ActionEvent event) throws IOException {
    	playButtonSound();
        openNameScene(event, 2);
    }

    public void chooseThreePlayers(ActionEvent event) throws IOException {
    	playButtonSound();
        openNameScene(event, 3);
    }

    public void chooseFourPlayers(ActionEvent event) throws IOException {
    	playButtonSound();
        openNameScene(event, 4);
    }

    private void openNameScene(ActionEvent event, int nbPlayers) throws IOException {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/PlayerNamesScene.fxml"));
        Parent root = loader.load();

        PlayerNamesController controller = loader.getController();
        controller.setNbPlayers(nbPlayers);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();

        double width = stage.getScene().getWidth();
        double height = stage.getScene().getHeight();

        Scene scene = new Scene(root, width, height);

        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
}