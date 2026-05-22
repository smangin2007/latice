package latice.application;


import java.util.List;

import latice.model.Constants;
import latice.model.GameBoard;
import latice.model.Pool;
import latice.model.Position;
import latice.model.Rack;
import latice.model.SpecialSquare;
import latice.model.TileBag;
import latice.model.tile.Tile;

public class LaticeApplicationConsole implements GameView{

	public static final String DIVIDER_GAMEBOARD = "-------------------------------------------\n";
	public static final String EMPTY_SQUARE = "\033[8m\u26a0\033[28m";
	public static final String REMOVE_COLOR = "\033[0m";
	
	public static GameBoard gameBoard;
	public static Rack currentPlayerRack;
	@Override
	public void showRack() {
		for (Tile tile : this.currentPlayerRack.tiles()) {
			System.out.println(tile);
		}
	}
	
	public String tileToAscii(Tile tile) {
		return tile.getColor().ascii() + tile.getShape().ascii() + REMOVE_COLOR;
	}
	
	public String newSquare(String text) {
		return "| " + text + " ";
	}
	
	public String newRowAscii() {
		return "|\n" + DIVIDER_GAMEBOARD ;
	}
	
	@Override
	public void showGameBoard() {
		StringBuilder gameBoardAscii = new StringBuilder(DIVIDER_GAMEBOARD);
		for (int i=1; i < Constants.NB_ROWS_GAMEBOARD+1;i++) {
			for (int j=1; j < Constants.NB_COLS_GAMEBOARD+1;j++) {
				Position positionSearched = new Position(i,j);
				if (this.gameBoard.board().containsKey(positionSearched)) {	
					gameBoardAscii.append(newSquare(tileToAscii(this.gameBoard.board().get(positionSearched))));
				} else if (GameBoard.SUN_POSITIONS.contains(positionSearched)){
					gameBoardAscii.append(newSquare(SpecialSquare.SUN.ascii()));
				} else if (GameBoard.MOON_POSITION.equals(positionSearched)){
					gameBoardAscii.append(newSquare(SpecialSquare.MOON.ascii()));
				} else {
					gameBoardAscii.append(newSquare(EMPTY_SQUARE));
				}
			}
			gameBoardAscii.append(newRowAscii());
		}
		System.out.println(gameBoardAscii.toString());
	}
	
	public static void main(String[] args) {
		LaticeApplicationConsole console = new LaticeApplicationConsole();
		
		TileBag tileBag = new TileBag();
		
		List<Pool> pools = tileBag.splitIntoPools(2);
		
		Pool pool1 = pools.getFirst();
		Pool pool2 = pools.getFirst();
		
		Rack rack1 = new Rack();
		Rack rack2 = new Rack();
		
		rack1.initTiles(pool1);
		rack2.initTiles(pool2);
		
		currentPlayerRack = rack1;
		
		System.out.println("rack 1 :\n");
		console.showRack();
		
		System.out.println("\n\nPlaying the first tile of rack 1 : \n");
		System.out.println(rack1.playTile(0));
		
		System.out.println("\n\nrack 1 :\n");
		console.showRack();
		
		System.out.println("\n\ndrawing a tile for rack 1 : \n");
		rack1.draw(pool1);
		console.showRack();
		System.out.println("\n\n");
		rack1.draw(pool1);
		
		gameBoard = new GameBoard();
		console.showGameBoard();
	
	}
}
