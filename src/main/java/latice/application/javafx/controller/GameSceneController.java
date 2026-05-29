package latice.application.javafx.controller;

import java.util.Arrays;

import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import latice.application.GameView;
import latice.model.Constants;
import latice.model.GameBoard;
import latice.model.Position;
import latice.model.Referee;
import latice.model.tile.Tile;
import latice.util.OutOfBoundsException;
import latice.view.SquareView;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.application.Platform;
import javafx.scene.media.AudioClip;

public class GameSceneController implements GameView{

    @FXML
    private GridPane gridPane;

    @FXML
    private GridPane rackPane;

    private Tile draggedTile;
    private StackPane draggedCell;
    private Referee referee;
    
    @FXML
    private Label currentPlayerLabel;
    
    @FXML
    private Label scoreLabel;
    
    @FXML
    private Label turnsLeftLabel;
    
    @FXML
    public void quitGame() {
    	playButtonSound();
        Platform.exit();
    }
    
    private AudioClip buttonSound;
    
    @FXML
    public void initialize() {
    	
    	buttonSound = new AudioClip(
    		    getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
    		);

        showGameBoard();
        
        referee = new Referee();
        referee.startGame(Arrays.asList("player1","player2"));
        currentPlayerLabel.setText("Joueur actuel : " + referee.getCurrentPlayer().getName());
        updateScoreLabel();
        updateTurnsLeftLabel();
        showRack();
    }
    
    private void updateScoreLabel() {
        scoreLabel.setText(
            "Score : " + referee.getCurrentPlayer().getNbPoints()
        );
    }
    
    private void updateTurnsLeftLabel() {
        turnsLeftLabel.setText(
            "Tours restants : " + referee.getCyclesLeft()
        );
    }
    
    @FXML
    public void endTurn(ActionEvent event) {
    	
    	playButtonSound();
    	
        while (referee.getCurrentPlayer().getRack().tiles().size() < Constants.NB_MAX_TILES_RACK) {
            referee.getCurrentPlayer().getRack().draw(
                referee.getCurrentPlayer().getPool()
            );
        }

        referee.nextPlayer();

        updateScoreLabel();
        updateTurnsLeftLabel();

        currentPlayerLabel.setText("Joueur actuel : " + referee.getCurrentPlayer().getName());

        showRack();
    }

    public void showRack() {
        rackPane.getChildren().clear();
        int col = 0;
        for (Tile tile : referee.getCurrentPlayer().getRack().tiles()) {
            String shapeName = tile.getShape().name().toLowerCase();
            String colorName = tile.getColor().name().toLowerCase();
            String imagePath = "/images/" + shapeName + "_" + colorName + ".png";
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(75);
            imageView.setFitHeight(75);
            StackPane cell = new StackPane(imageView);
           
            manageSourceDnD(tile, image, cell);

            rackPane.add(cell, col++, 0);
        }
    }

	private void manageSourceDnD(Tile tile, Image image, StackPane cell) {
		cell.setOnDragDetected(event -> {

		    draggedTile = tile;
		    draggedCell = cell;
		    Dragboard db = cell.startDragAndDrop(TransferMode.MOVE);
		    ClipboardContent content = new ClipboardContent();
		    content.putString("tile");
		    db.setContent(content);
		    db.setDragView(image, 37, 37);
		    event.consume();
		});
	}
    
    private void manageTargetDnD(SquareView cell) {
		cell.setOnDragOver(event -> {
		    if (event.getGestureSource() != cell && event.getDragboard().hasString()) {
		        event.acceptTransferModes(TransferMode.MOVE);
		    }
		    event.consume();
		});
			
		// Handle tile drop
		cell.setOnDragDropped(event -> {
		    Dragboard db = event.getDragboard();
		    boolean success = false;

		    if (db.hasString() && draggedTile != null) {
		    	try {
		    		success = referee.playTile(cell.getPosition(), draggedTile);
		    	} catch (OutOfBoundsException e) {
		    		//TODO add label error maybe ?
		    		System.out.println(e.getMessage());
		    	}
		    	
		    	if (success) {

		    	    referee.getCurrentPlayer().getRack().removeTile(draggedTile);

		    	    String shapeName = draggedTile.getShape().name().toLowerCase();
		    	    String colorName = draggedTile.getColor().name().toLowerCase();
		    	    String imagePath = "/images/" + shapeName + "_" + colorName + ".png";

		    	    Image tileImage = new Image(getClass().getResourceAsStream(imagePath));

		    	    ImageView tileView = new ImageView(tileImage);

		    	    tileView.setFitWidth(65);
		    	    tileView.setFitHeight(65);

		    	    cell.getChildren().add(tileView);

		    	    rackPane.getChildren().remove(draggedCell);
		    	    updateScoreLabel();
		    	}	        
		    }
		    // Event drag completion
		    event.setDropCompleted(success);
		    event.consume();
		});
	}
    
    private void playButtonSound() {
        try {
            System.out.println(getClass().getResource("/sounds/ButtonSound.wav"));

            AudioClip sound = new AudioClip(
                getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
            );

            sound.setVolume(1.0);
            sound.play();

        } catch (Exception e) {
            System.out.println("Sound error: " + e.getMessage());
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
                SquareView cell = new SquareView(new Position(row,col), imageView);
                
                manageTargetDnD(cell);
                
                gridPane.add(cell, col - 1, row - 1);
            }
        }
		
	}
}