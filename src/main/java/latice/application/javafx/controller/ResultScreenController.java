package latice.application.javafx.controller;

import javafx.event.ActionEvent; 
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.media.AudioClip;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import latice.model.Player;
import latice.model.Referee;

public class ResultScreenController {

	private AudioClip buttonSound;
    
    @FXML
    public void initialize() {
        buttonSound = new AudioClip(
            getClass().getResource("/sounds/ButtonSound.wav").toExternalForm()
        );
    }

    private void playButtonSound() {
        if (buttonSound != null) {
            buttonSound.play();
        }
    }
    
    @FXML
    void returnToMenu(ActionEvent event) throws Exception{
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
    private GridPane resultsGrid;
    
    @FXML
    private Label winnerLabel;
    
    public void showResults(Referee referee) {

        resultsGrid.getChildren().clear();

        referee.sortPlayesrByNbPlayedTiles();
        
        if (referee.getPlayers().get(0).getNbPlayedTiles().equals(referee.getPlayers().get(1).getNbPlayedTiles())) {
        	    winnerLabel.setText("Égalité !");
        	} else {
        	    winnerLabel.setText(referee.getPlayers().get(0).getName() + " a gagné !");
        	}

        resultsGrid.add(new Label("Rang"), 0, 0);
        resultsGrid.add(new Label("Joueur"), 1, 0);
        resultsGrid.add(new Label("Tuiles jouées"), 2, 0);
        resultsGrid.add(new Label("Réserve restante"), 3, 0);

        int row = 1;
        int rank = 1;

        Integer lastPlayerPlayedTiles = referee.getPlayers().getFirst().getNbPlayedTiles();
        
        for (Player player : referee.getPlayers()) {
        	
        	if (player.getNbPlayedTiles() < lastPlayerPlayedTiles) {
        		lastPlayerPlayedTiles = player.getNbPlayedTiles();
        		rank++;
        	}
        	resultsGrid.add(new Label(String.valueOf(rank)), 0, row);
        	resultsGrid.add(new Label(player.getName()), 1, row);
        	resultsGrid.add(new Label(String.valueOf(player.getNbPlayedTiles())), 2, row);
        	resultsGrid.add(new Label(String.valueOf(player.getPool().getSize())), 3, row);
        	
            row++;
        }
    }
}
