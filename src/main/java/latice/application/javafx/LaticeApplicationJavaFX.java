package latice.application.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import javafx.scene.input.KeyCombination;

public class LaticeApplicationJavaFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        Parent root = FXMLLoader.load(
            getClass().getResource("/view/GameScene.fxml")
        );

        Scene scene = new Scene(root);

        stage.setTitle("Latice");
        stage.setScene(scene);

        //Plein écran
        stage.setFullScreen(true);

        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}