package latice.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import latice.model.tile.Tile;
import latice.util.OutOfBoundsException;

public class Referee {

	private GameBoard gameBoard;
	private List<Player> players;
	private Player currentPlayer;
	
	public Referee(GameBoard gameBoard, List<Player> players,Player currentPlayer) {
		this.gameBoard = gameBoard;
		this.players = players;
		this.currentPlayer = currentPlayer;
	}
	
	public Referee() {
		this(new GameBoard(),new ArrayList<>(),null);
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
		this.players.clear();
		createPlayers(playerNames,pools);
		
		for(Player player : players) {
			player.initRack();
		}
		
		currentPlayer = chooseRandomPlayer();
	}
	
	public Boolean playTile(Position position,Tile tile) throws OutOfBoundsException {
		boolean tileIsPlayable = false;
		
		if (position.column() < 1 || position.row() < 1 || position.column() > Constants.NB_COLS_GAMEBOARD|| position.row() > Constants.NB_ROWS_GAMEBOARD) {
			throw new OutOfBoundsException("Position is not possible");
		} else if (gameBoard.isEmpty() && position.equals(GameBoard.MOON_POSITION)) {
				tileIsPlayable = true; 
		} else {
			
			
			List<Tile> adjacentTiles = adjacentTiles(position,tile);
			
			int nbAdjacentMatchingTiles = numberOfadjacentMatchingTiles(tile, adjacentTiles);
			
			if (nbAdjacentMatchingTiles!=0 && nbAdjacentMatchingTiles == adjacentTiles.size()) {
				tileIsPlayable = true;
				givePointsToCurrentPlayers(numberOfPoints(nbAdjacentMatchingTiles));
			}
		}
		
		if (tileIsPlayable) {
			return gameBoard.play(position, tile);
		}
		
		return tileIsPlayable;
	}
	
	public List<Tile> adjacentTiles(Position position,Tile tile){
		List<Tile> adjacentTiles = new ArrayList<>();
		List<Position> adjacentPositions = new ArrayList<>();
		
		adjacentPositions.add(new Position(position.row(),position.column()-1));
		adjacentPositions.add(new Position(position.row(),position.column()+1));
		adjacentPositions.add(new Position(position.row()+1,position.column()));
		adjacentPositions.add(new Position(position.row()-1,position.column()));
		
		for(Position adjacentPosition : adjacentPositions) {
			if (gameBoard.isTileAt(adjacentPosition)) {
				adjacentTiles.add(gameBoard.tileAt(adjacentPosition));
			}
		}
		
		return adjacentTiles;
	}
	
	public Integer numberOfadjacentMatchingTiles(Tile tile, List<Tile> adjacentTiles) {
		int nbAdjacentMatchingTiles = 0;
		
		for(Tile adjacentTile : adjacentTiles) {
			if(tile.matches(adjacentTile)) {
				nbAdjacentMatchingTiles++;
			}
		}
		
		return nbAdjacentMatchingTiles;
	}

	public Integer numberOfPoints(Integer nbAdjacentTiles) {
		if (nbAdjacentTiles == 2) {
			return 1;
		} else if  (nbAdjacentTiles == 3) {
			return 2;
		} else if  (nbAdjacentTiles == 4) {
			return 4;
		}
		return 0;
	}
	
	public void givePointsToCurrentPlayers(Integer nbPoints) {
		currentPlayer.setNbPoints(currentPlayer.getNbPoints() + nbPoints);
	}
	
	public GameBoard getGameBoard() {
		return gameBoard;
	}

	public List<Player> getPlayers() {
		return players;
	}
	
	public Player getCurrentPlayer() {
		return currentPlayer;
	}

	public void setCurrentPlayer(Player currentPlayer) {
		this.currentPlayer = currentPlayer;
	}
}
