package latice.application.javafx.controller;

import java.util.Arrays;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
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
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.application.Platform;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import javafx.fxml.FXML;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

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
    private Label lblActions;
    
    @FXML
    private ImageView seaBackground;
    
    private AudioClip buttonSound;
    
    @FXML
    public void initialize() {
    	
    	Image seaGif = new Image(
    	        getClass().getResource("/images/sea.gif").toExternalForm()
    	);

    	seaBackground.setImage(seaGif);
    	
    	seaBackground.fitWidthProperty().bind(gridPane.widthProperty());
    	seaBackground.fitHeightProperty().bind(gridPane.heightProperty());
    	
    	buttonSound = new AudioClip(
    		    getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
    		);

        showGameBoard();
        
        referee = new Referee();
        referee.startGame(Arrays.asList("player1","player2"));
        currentPlayerLabel.setText("Joueur actuel : " + referee.getCurrentPlayer().getName());
        updateScoreLabel();
        updateTurnsLeftLabel();
        updateActionsLabel();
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
    
    private void updateActionsLabel(){
    	 lblActions.setText(
    	     "Actions restants : " + referee.getNbActionsLeft()
    	 );
    }
    
    @FXML
    public void resumeGame(ActionEvent event) throws Exception{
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
    
    @FXML
    public void endTurn(ActionEvent event) {

        playButtonSound();

        referee.getCurrentPlayer().drawUntillRackIsFull();

        referee.nextPlayer();

        updateScoreLabel();
        updateTurnsLeftLabel();
        updateActionsLabel();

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
		    ImageView dragView = new ImageView(image);
		    dragView.setFitWidth(95);
		    dragView.setFitHeight(95);
		    dragView.setPreserveRatio(true);

		    db.setDragView(dragView.snapshot(null, null),37,37);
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
		    	    updateActionsLabel();
		    	}	        
		    }
		    // Event drag completion
		    event.setDropCompleted(success);
		    event.consume();
		});
	}
    
    private void playButtonSound() {
        try {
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

	    Image sun = new Image(getClass().getResourceAsStream("/images/sun.png"));
	    Image moon = new Image(getClass().getResourceAsStream("/images/moon.png"));

	    for (int row = 1; row <= Constants.NB_ROWS_GAMEBOARD; row++) {
	        for (int col = 1; col <= Constants.NB_COLS_GAMEBOARD; col++) {

	            Position pos = new Position(row, col);
	            Image img = null;

	            if (GameBoard.SUN_POSITIONS.contains(pos)) {
	                img = sun;
	            } else if (GameBoard.MOON_POSITION.equals(pos)) {
	                img = moon;
	            }

	            ImageView imageView = new ImageView();

	            if (img != null) {
	                imageView.setImage(img);
	            }

	            imageView.setFitWidth(75);
	            imageView.setFitHeight(75);

	            SquareView cell = new SquareView(new Position(row, col), imageView);

	            manageTargetDnD(cell);

	            gridPane.add(cell, col - 1, row - 1);
	        }
	    }
	}
}