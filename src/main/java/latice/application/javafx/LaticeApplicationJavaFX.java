package latice.application.javafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.Parent;
import javafx.stage.Stage;
import latice.application.javafx.controller.GameSceneController;
import latice.model.Pool;
import latice.model.Rack;
import latice.model.TileBag;

public class LaticeApplicationJavaFX extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/GameScene.fxml"));
        Parent root = loader.load();
        GameSceneController controller = loader.getController();

        TileBag tileBag = new TileBag();
        Pool pool = tileBag.splitIntoPools(1).getFirst();
        Rack rack = new Rack();
        rack.initTiles(pool);
        controller.showRack(rack);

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