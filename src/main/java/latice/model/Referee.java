package latice.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import latice.model.tile.Tile;
import latice.util.OutOfBoundsException;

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
		return players.get((int)(Math.random()*players.size()));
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
	}
	
	public Boolean playTile(Position position,Tile tile) throws OutOfBoundsException {
		if (position.column() < 1 || position.row() < 1 || position.column() > Constants.NB_COLS_GAMEBOARD|| position.row() > Constants.NB_ROWS_GAMEBOARD) {
			throw new OutOfBoundsException("Position is not possible");
		}
		
		Boolean tileIsPlayable = false;
		
		if (gameBoard.isEmpty() && position.equals(GameBoard.MOON_POSITION)) {
				tileIsPlayable = true; 
				System.out.println("a");
		}
			
		
		List<Tile> adjacentTiles = new ArrayList<>();
		List<Position> adjacentPositions = Arrays.asList(new Position(position.row(),position.column()-1),
														new Position(position.row(),position.column()+1),
														new Position(position.row()+1,position.column()),
														new Position(position.row()-1,position.column()));
		
		for(Position adjacentPosition : adjacentPositions) {
			if (gameBoard.isTileAt(adjacentPosition)) {
				adjacentTiles.add(gameBoard.tileAt(adjacentPosition));
			}
		}
		
		for(Tile adjacentTile : adjacentTiles) {
			tileIsPlayable = tileIsPlayable || tile.matches(adjacentTile);
		}
		
		if (tileIsPlayable) {
			gameBoard.play(position, tile);
		}
		
		return tileIsPlayable;
	}
	
	public GameBoard getGameBoard() {
		return gameBoard;
	}

	public List<Player> getPlayers() {
		return players;
	}
}
