package latice.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Referee {

	private GameBoard gameBoard;
	private List<Player> players;
	
	
	
	
	public Referee(GameBoard gameBoard, List<Player> players) {
		this.gameBoard = gameBoard;
		this.players = players;
	}
	
	public Referee() {
		this(new GameBoard(),new ArrayList<>());
	}

	public Player chooseRandomPlayer() {
		Random random = new Random();
		return players.get(random.nextInt(players.size()));
	}
	
	public void createPlayers(List<String> playerNames,List<Pool> pools) {
		for (int i = 0; i <playerNames.size(); i++) {
			players.add(new Player(playerNames.get(i), pools.get(i)));
		}
	}
	
	public void startGame(List<String> playerNames) {
		TileBag tileBag = new TileBag();
		List<Pool> pools = tileBag.splitIntoPools(playerNames.size());
		createPlayers(playerNames,pools);
		
		for(Player player : players) {
			player.initRack();
		}
		
		Player currentPlayer = chooseRandomPlayer();
		
		
	}
	
	
	
}
