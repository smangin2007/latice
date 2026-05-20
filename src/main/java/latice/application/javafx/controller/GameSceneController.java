package latice.application.javafx.controller;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import latice.application.GameView;
import latice.model.Constants;
import latice.model.GameBoard;
import latice.model.Position;
import latice.model.Rack;
import latice.model.tile.Tile;

public class GameSceneController implements GameView{

    @FXML
    private GridPane gridPane;

    @FXML
    private GridPane rackPane;

    @FXML
    public void initialize() {
       showGameBoard();
    }

    public void showRack(Rack rack) {
        rackPane.getChildren().clear();
        int col = 0;
        for (Tile tile : rack.tiles()) {
            String shapeName = tile.getShape().name().toLowerCase();
            String colorName = tile.getColor().name().toLowerCase();
            String imagePath = "/images/" + shapeName + "_" + colorName + ".png";
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(75);
            imageView.setFitHeight(75);
            StackPane cell = new StackPane(imageView);
            cell.setStyle("-fx-border-color: #444;");
            rackPane.add(cell, col++, 0);
        }
    }

	@Override
	public void showGameBoard() {
		 Image normal = new Image(getClass().getResourceAsStream("/images/square.jpg"));
	     Image sun = new Image(getClass().getResourceAsStream("/images/sun.jpg"));
	     Image moon = new Image(getClass().getResourceAsStream("/images/moon.jpg"));

	     for (int row = 1; row <= Constants.NB_ROWS_GAMEBOARD; row++) {
	    	 for (int col = 1; col <= Constants.NB_COLS_GAMEBOARD; col++) {
	    		 Position pos = new Position(row, col);
	             Image img;
	             if (GameBoard.SUN_POSITIONS.contains(pos)) {
	                img = sun;
	             } else if (GameBoard.MOON_POSITION.equals(pos)) {
	                img = moon;
	             } else {
	                img = normal;
	             }
	             ImageView imageView = new ImageView(img);
	             imageView.setFitWidth(75);
	             imageView.setFitHeight(75);
	             imageView.setPreserveRatio(false);
	             StackPane cell = new StackPane(imageView);
	             cell.setStyle("-fx-border-color: #444;");
	             gridPane.add(cell, col - 1, row - 1);
	        }
	    }
	}
}