package latice.application.javafx.controller;

import java.io.IOException; 

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import latice.application.javafx.util.MusicManager;
import javafx.fxml.FXML;


public class ChoosePlayersController {
	
	@FXML
	public void initialize() {
	    MusicManager.playMenuMusic();
	}

    public void chooseTwoPlayers(ActionEvent event) throws IOException {
        openNameScene(event, 2);
    }

    public void chooseThreePlayers(ActionEvent event) throws IOException {
        openNameScene(event, 3);
    }

    public void chooseFourPlayers(ActionEvent event) throws IOException {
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