package latice.application.javafx.controller;

import java.io.IOException;  
import java.util.List;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.media.AudioClip;
import javafx.stage.Modality;
import javafx.stage.Stage;
import latice.application.GameView;
import latice.model.Constants;
import latice.model.GameBoard;
import latice.model.Position;
import latice.model.Referee;
import latice.model.tile.Tile;
import latice.util.OutOfBoundsException;
import latice.view.SquareView;
import javafx.scene.layout.VBox;
import latice.model.Player;
import latice.application.javafx.util.MusicManager;
import javafx.event.EventHandler;
import javafx.scene.input.DragEvent;
import javafx.scene.input.MouseEvent;


public class GameSceneController implements GameView{

    @FXML
    private GridPane gridPane;

    @FXML
    private GridPane rackPane;

    private Tile draggedTile;
    private StackPane draggedCell;
    private Referee referee;
    
    @FXML
    private Label lblCurrentPlayer;
    
    @FXML
    private Label lblScore;
    
    @FXML
    private Label lblTurnsLeft;
    
    @FXML
    private Label lblActions;
    
    @FXML
    private VBox playersBox;
    
    private AudioClip buttonSound;
    
    @FXML
    public void initialize() {

        buttonSound = new AudioClip(getClass().getResource("/sounds/ButtonSound.wav").toExternalForm());

        showGameBoard();
    }
    
    public void startGameWithPlayers(List<String> playerNames) {
    	MusicManager.stopMenuMusic();
    	MusicManager.playGameMusic();
    	
        referee = new Referee();
        referee.startGame(playerNames);

        lblCurrentPlayer.setText("Joueur actuel : " + referee.getCurrentPlayer().getName());

        updateScoreLabel();
        updateTurnsLeftLabel();
        updateActionsLabel();
        updatePlayersBox();
        showRack();
    }
    
    private void updateScoreLabel() {
    	lblScore.setText("Score : " + referee.getCurrentPlayer().getNbPoints());
    }
    
    private void updateTurnsLeftLabel() {
        lblTurnsLeft.setText("Tours restants : " + referee.getCyclesLeft()
        );
    }
    
    private void updateActionsLabel(){
    	 lblActions.setText("Actions restants : " + referee.getNbActionsLeft()
    	 );
    }
    
    private void updatePlayersBox() {
        playersBox.getChildren().clear();

        for (Player player : referee.getPlayers()) {
        	Label label = new Label(
        			player.getName() + " : " + player.getTotalTiles() + " tuiles"
        		);

            label.getStyleClass().add("side-text");

            if (player == referee.getCurrentPlayer()) {
                label.setText("> " + label.getText());
            }

            playersBox.getChildren().add(label);
        }
    }
    
    @FXML
    public void buyAction(ActionEvent event) {
        playButtonSound();

        referee.currentPlayerBuysAction();

        updateScoreLabel();
        updateActionsLabel();
    }
    
    @FXML
    public void exchangeRack(ActionEvent event) {
        playButtonSound();

        referee.exchangeRackOfCurrentPlayer();

        showRack();
        updateActionsLabel();
    }
    
    @FXML
    public void resumeGame(ActionEvent event){
    	playButtonSound();
    	try {
    	endGame(event);
    	} catch (IOException e) {
    		Platform.exit();
    	}
    }
    
    @FXML
    public void endTurn(ActionEvent event) throws IOException{
    	
    	playButtonSound();
    	
    	referee.getCurrentPlayer().drawUntillRackIsFull();
        referee.nextPlayer();
        
        if (referee.isGameEnd()) {
        	endGame(event);
        }

        updateScoreLabel();
        updateTurnsLeftLabel();
        updateActionsLabel();
        updatePlayersBox();
        

        lblCurrentPlayer.setText("Joueur actuel : " + referee.getCurrentPlayer().getName());
        

        showRack();
    }
    
    public void endGame(ActionEvent event) throws IOException{
 
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/ResultScene.fxml"));
        Parent root = loader.load();
        
        ResultScreenController controller = loader.getController();
        controller.showResults(referee);
        
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        
        double width = stage.getScene().getWidth();
        double height = stage.getScene().getHeight();
        
        Scene scene = new Scene(root, width, height);
        
        stage.setScene(scene);
        stage.setMaximized(true);
        stage.show();
    }
    
    @FXML
    public void showRules(ActionEvent event) throws IOException {
        playButtonSound();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/RuleScene.fxml"));
        Parent root = loader.load();

        RuleSceneController controller = loader.getController();
        controller.setOpenedAsModal(true);

        Stage rulesStage = new Stage();
        rulesStage.setTitle("Règles");
        rulesStage.setScene(new Scene(root, 900, 700));
        rulesStage.initOwner(((Node) event.getSource()).getScene().getWindow());
        rulesStage.initModality(Modality.WINDOW_MODAL);
        rulesStage.setResizable(false);
        rulesStage.showAndWait();
    }

    public void showRack() {
        rackPane.getChildren().clear();
        int col = 0;
        for (Tile tile : referee.getCurrentPlayer().getRack().getTiles()) {
            String shapeName = tile.getShape().name().toLowerCase();
            String colorName = tile.getColor().name().toLowerCase();
            String imagePath = "/images/" + shapeName + "_" + colorName + ".png";
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            ImageView imageView = new ImageView(image);
            imageView.setFitWidth(75);
            imageView.setFitHeight(75);
            
            StackPane cell = new StackPane(imageView);
            cell.setMinSize(75, 75);
            cell.setPrefSize(75, 75);
            cell.setMaxSize(75, 75);
           
            manageSourceDnD(tile, image, cell);

            rackPane.add(cell, col++, 0);
        }
    }
    
	private void manageSourceDnD(Tile tile, Image image, StackPane cell) {
	    cell.setOnDragDetected(new EventHandler<MouseEvent>() {
	        @Override
	        public void handle(MouseEvent event) {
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
	            db.setDragView(dragView.snapshot(null, null), 37, 37);
	            event.consume();
	        }
	    });
	}

	private void manageTargetDnD(SquareView cell) {
	    cell.setOnDragOver(new EventHandler<DragEvent>() {

	        @Override
	        public void handle(DragEvent event) {

	            if (event.getGestureSource() != cell && event.getDragboard().hasString()) {
	                event.acceptTransferModes(TransferMode.MOVE);
	            }

	            event.consume();
	        }
	    });

	    cell.setOnDragDropped(new EventHandler<DragEvent>() {

	        @Override
	        public void handle(DragEvent event) {

	            Dragboard db = event.getDragboard();
	            boolean success = false;;
	            if (db.hasString() && draggedTile != null) {
	                try {
	                    success = referee.playTile(cell.getPosition(), draggedTile);
	                } catch (OutOfBoundsException e) {
	                    System.out.println(e.getMessage());
	                }
	                if (success) {
	                    String shapeName = draggedTile.getShape().name().toLowerCase();
	                    String colorName = draggedTile.getColor().name().toLowerCase();
	                    String imagePath = "/images/" + shapeName + "_" + colorName + ".png";
	                    Image tileImage = new Image(getClass().getResourceAsStream(imagePath));
	                    ImageView tileView = new ImageView(tileImage);
	                    tileView.setFitWidth(65);
	                    tileView.setFitHeight(65);
	                    cell.getChildren().add(tileView);
	                    draggedCell.getChildren().clear();
	                    updateScoreLabel();
	                    updateActionsLabel();
	                    updatePlayersBox();
	                }
	            }
	            event.setDropCompleted(success);
	            event.consume();
	        }
	    });
	}
    
    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play(MusicManager.getSoundVolume());
        }
    }
    
    @FXML
    public void showSettings(ActionEvent event) throws IOException {
        playButtonSound();

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/view/SettingsScene.fxml"));
        Parent root = loader.load();

        Stage settingsStage = new Stage();
        settingsStage.setTitle("Paramètres");
        settingsStage.setScene(new Scene(root, 400, 320));
        settingsStage.initOwner(((Node) event.getSource()).getScene().getWindow());
        settingsStage.setResizable(false);
        settingsStage.showAndWait();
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