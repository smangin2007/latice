package latice.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import latice.model.tile.Tile;
import latice.util.OutOfBoundsException;

public class Referee {

	private GameBoard gameBoard;
	private List<Player> players;
	private Player currentPlayer;
	private Player startingPlayer;
	private Integer cyclesLeft;
	private Integer nbActionsLeft;
	
	public Referee(GameBoard gameBoard, List<Player> players,Player currentPlayer,Integer cyclesLeft,Integer nbActionsLeft) {
		this.gameBoard = gameBoard;
		this.players = players;
		this.currentPlayer = currentPlayer;
		this.cyclesLeft = cyclesLeft;
		this.nbActionsLeft = nbActionsLeft;
	}
	
	public Referee() {
		this(new GameBoard(),new ArrayList<>(),null,-1,1);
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
		//TODO add execption for nbOfPlayers to be between 2 and 4
		TileBag tileBag = new TileBag();
		tileBag.initAllTiles();
		List<Pool> pools = tileBag.splitIntoPools(playerNames.size());
		this.players.clear();
		createPlayers(playerNames,pools);
		
		for(Player player : players) {
			player.initRack();
		}
		
		startingPlayer = chooseRandomPlayer();
		currentPlayer = startingPlayer;
		
		if (players.size() == 2) {
			this.cyclesLeft = Constants.NB_CYCLE_2_PLAYERS;
		} else if (players.size() == 3) {
			this.cyclesLeft = Constants.NB_CYCLE_3_PLAYERS;
		} else {
			this.cyclesLeft = Constants.NB_CYCLE_4_PLAYERS;
		}
	}
	
	public void nextPlayer() {
		try {
			currentPlayer = players.get(players.indexOf(currentPlayer)+1);
		} catch (IndexOutOfBoundsException e) {
			currentPlayer = players.get(0);
		}
		
		if (currentPlayer == startingPlayer) {
			cyclesLeft--;
		}
		
		nbActionsLeft = 1;
	}
	
	public Boolean isGameEnd() {
		return (cyclesLeft == 0);
	}
	
	public void sortPlayesrByNbPlayedTiles() {
		Collections.sort(players,new ComparatorNbPlayedTiles());
	}
	
	public Boolean playTile(Position position,Tile tile) throws OutOfBoundsException {
		boolean tileIsPlayable = false;
		
		if (position.column() < 1 || position.row() < 1 || position.column() > Constants.NB_COLS_GAMEBOARD|| position.row() > Constants.NB_ROWS_GAMEBOARD) {
			throw new OutOfBoundsException("Position is not possible");
		} else if (nbActionsLeft <= 0){
			return tileIsPlayable;
		} else if (gameBoard.isEmpty() && position.equals(GameBoard.MOON_POSITION)) {
			tileIsPlayable = true; 
		} else {
			
			
			List<Tile> adjacentTiles = adjacentTiles(position);
			
			int nbAdjacentMatchingTiles = numberOfadjacentMatchingTiles(tile, adjacentTiles);
			
			if (nbAdjacentMatchingTiles!=0 && nbAdjacentMatchingTiles == adjacentTiles.size()) {
				tileIsPlayable = true;
				
				int nbPoints = numberOfPoints(nbAdjacentMatchingTiles);
				
				if(GameBoard.SUN_POSITIONS.contains(position)) {
					nbPoints = nbPoints + 2;
				}
				
				givePointsToCurrentPlayer(nbPoints);
			}
		}
		
		if (tileIsPlayable) {
			nbActionsLeft--;
			addPlayedTileToCurrentPlayer();
			currentPlayer.removeTile(tile);
			return gameBoard.play(position, tile);
		}
		
		return tileIsPlayable;
	}
	
	public List<Tile> adjacentTiles(Position position){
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
	
	public boolean exchangeRackOfCurrentPlayer() {
		if (nbActionsLeft > 0) {
			currentPlayer.clearRack();
			currentPlayer.getPool().shuffle();
			currentPlayer.drawUntillRackIsFull();
			nbActionsLeft--;
			return true;
		} else {
			return false;
		}
	}
	
	public boolean currentPlayerBuysAction() {
		if (currentPlayer.getNbPoints() >= 2) {
			currentPlayer.setNbPoints(currentPlayer.getNbPoints() - 2);
			nbActionsLeft++;
			return true;
		} else {
			return false;
		}
	}
	
	public void givePointsToCurrentPlayer(Integer nbPoints) {
		currentPlayer.setNbPoints(currentPlayer.getNbPoints() + nbPoints);
	}
	
	public void addPlayedTileToCurrentPlayer() {
		currentPlayer.setNbPlayedTiles(currentPlayer.getNbPlayedTiles() + 1);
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
	
	public Integer getCyclesLeft() {
	    return cyclesLeft;
	}

	public Integer getNbActionsLeft() {
		return nbActionsLeft;
	}
	
	public void setCurrentPlayer(Player currentPlayer) {
		this.currentPlayer = currentPlayer;
	}

	public void setNbActionsLeft(Integer nbActionsLeft) {
		this.nbActionsLeft = nbActionsLeft;
	}	
}
