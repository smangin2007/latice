package latice.application.javafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;

public class ResultScreenController {

	private AudioClip buttonSound;
    
    @FXML
    public void initialize() {
        buttonSound = new AudioClip(
            getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
        );
    }

    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play();
        }
    }
    
    @FXML
    void returnToMenu(ActionEvent event) throws Exception{
    	playButtonSound();
    	 
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/MenuScene.fxml"));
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
