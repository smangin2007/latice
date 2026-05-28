package latice.application.javafx.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class MenuSceneController {

	@FXML
	public void startGame(ActionEvent event) throws Exception {
	    FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/GameScene.fxml"));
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