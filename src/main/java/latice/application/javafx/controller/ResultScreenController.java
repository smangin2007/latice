package latice.application.javafx.controller;

import java.io.IOException; 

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
import javafx.scene.layout.GridPane;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import latice.model.Player;
import latice.model.Referee;
import latice.application.javafx.util.MusicManager;

public class ResultScreenController {

	private static final String RESULT_TEXT = "result-text";

	private static final String RESULT_HEADER = "result-header";

	private AudioClip buttonSound;
    
	@FXML
	public void initialize() {

	    buttonSound = new AudioClip(
	        getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
	    );

	    Image bg = new Image(
	        getClass().getResource("/images/resultBackground.png").toExternalForm()
	    );

	    backgroundImage.setImage(bg);
	}

    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play(MusicManager.getSoundVolume());
        }
    }
    
    @FXML
    void quitGame(ActionEvent event) {
        playButtonSound();
        Platform.exit();
    }
    
    @FXML
    void returnToMenu(ActionEvent event) throws IOException{
    	playButtonSound();
    	
    	MusicManager.stopGameMusic();
    	MusicManager.playMenuMusic();
    	 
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
    private GridPane resultsGrid;
    
    @FXML
    private Label winnerLabel;
    
    @FXML
    private ImageView backgroundImage;
    
    public void showResults(Referee referee) {

        resultsGrid.getChildren().clear();

        referee.sortPlayesrByNbPlayedTiles();

        if (referee.getPlayers().get(0).getNbPlayedTiles().equals(referee.getPlayers().get(1).getNbPlayedTiles())) {
            winnerLabel.setText("Égalité !");
        } else {
            winnerLabel.setText(referee.getPlayers().get(0).getName() + " a gagné !");
        }

        Label rankHeader = new Label("Rang");
        rankHeader.getStyleClass().add(RESULT_HEADER);

        Label playerHeader = new Label("Joueur");
        playerHeader.getStyleClass().add(RESULT_HEADER);

        Label playedTilesHeader = new Label("Tuiles jouées");
        playedTilesHeader.getStyleClass().add(RESULT_HEADER);

        Label poolHeader = new Label("Réserve restante");
        poolHeader.getStyleClass().add(RESULT_HEADER);

        resultsGrid.add(rankHeader, 0, 0);
        resultsGrid.add(playerHeader, 1, 0);
        resultsGrid.add(playedTilesHeader, 2, 0);
        resultsGrid.add(poolHeader, 3, 0);

        int row = 1;
        int rank = 1;
        
        Integer lastPlayerNbPlayedTiles = referee.getPlayers().getFirst().getNbPlayedTiles();

        for (Player player : referee.getPlayers()) {

        	if (lastPlayerNbPlayedTiles > player.getNbPlayedTiles()) {
        		lastPlayerNbPlayedTiles = player.getNbPlayedTiles();
        		rank++;
        	}
        	
            Label rankLabel = new Label(String.valueOf(rank));
            rankLabel.getStyleClass().add(RESULT_TEXT);

            Label nameLabel = new Label(player.getName());
            nameLabel.getStyleClass().add(RESULT_TEXT);

            Label playedLabel = new Label(String.valueOf(player.getNbPlayedTiles()));
            playedLabel.getStyleClass().add(RESULT_TEXT);

            Label poolLabel = new Label(String.valueOf(player.getPool().getSize() + player.getRack().getSize()) );
            poolLabel.getStyleClass().add(RESULT_TEXT);

            resultsGrid.add(rankLabel, 0, row);
            resultsGrid.add(nameLabel, 1, row);
            resultsGrid.add(playedLabel, 2, row);
            resultsGrid.add(poolLabel, 3, row);

            row++;
         
        }
    }
}
