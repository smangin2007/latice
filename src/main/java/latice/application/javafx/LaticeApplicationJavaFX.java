package latice.application.javafx;

import java.util.Arrays;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import latice.application.javafx.controller.GameSceneController;
import latice.model.Player;
import latice.model.Referee;

public class LaticeApplicationJavaFX extends Application {

	Referee referee;
	Player currentPlayer;
	
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/GameScene.fxml"));
        Parent root = loader.load();
        GameSceneController controller = loader.getController();

        referee = new Referee();
        referee.startGame(Arrays.asList("player1","player2"));
        currentPlayer = referee.chooseRandomPlayer();
        controller.showRack(currentPlayer.getRack());

        Scene scene = new Scene(root);
        stage.setTitle("Latice");
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}