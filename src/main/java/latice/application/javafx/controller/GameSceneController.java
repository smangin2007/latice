package latice.application.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import latice.model.Position;

import static latice.model.Constants.SUN_POSITIONS;
import static latice.model.Constants.MOON_POSITIONS;

public class GameSceneController {

    @FXML
    private GridPane gridPane;

    @FXML
    public void initialize() {

        Image normal = new Image(getClass().getResourceAsStream("/images/square.jpg"));
        Image sun = new Image(getClass().getResourceAsStream("/images/sun.jpg"));
        Image moon = new Image(getClass().getResourceAsStream("/images/moon.jpg"));

        for (int row = 1; row <= 9; row++) {
            for (int col = 1; col <= 9; col++) {

                Position pos = new Position(row, col);

                Image img;

                if (SUN_POSITIONS.contains(pos)) {
                    img = sun;
                } else if (MOON_POSITIONS.contains(pos)) {
                    img = moon;
                } else {
                    img = normal;
                }

                ImageView imageView = new ImageView(img);
                imageView.setFitWidth(80);
                imageView.setFitHeight(80);
                imageView.setPreserveRatio(false);

                StackPane cell = new StackPane(imageView);

                cell.setStyle(
                        "-fx-border-color: #444;" +
                        "-fx-border-width: 1;"
                );

                gridPane.add(cell, col - 1, row - 1);
            }
        }
    }
}