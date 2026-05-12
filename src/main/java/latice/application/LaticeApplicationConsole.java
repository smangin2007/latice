package latice.application;

import java.util.ArrayList;

import latice.console.Console;
import latice.model.Constants;
import latice.model.GameBoard;
import latice.model.Pool;
import latice.model.Position;
import latice.model.Rack;
import latice.model.SquareType;
import latice.model.TileBag;
import latice.model.tile.Tile;

public class LaticeApplicationConsole implements GameView{

	public final String DIVIDER_GAMEBOARD = "-------------------------------------------";
	public final String EMPTY_SQUARE = "\033[8m\u26a0\033[28m";
	
	@Override
	public void showRack(Rack rack) {
		for (Tile tile : rack.tiles()) {
			System.out.println(tile);
		}
	}
	
	
	public String newTileAscii(Tile tile) {
		return "| " + tile.getColor().ascii() + tile.getShape().ascii() + " ";
	}
	
	public String newSpecialSquare(SquareType type) {
		return "| " + type.ascii() + " ";
	}
	
	public String emptySquare() {
		return "| " + EMPTY_SQUARE + " ";
	}
	
	public String newRowAscii() {
		return "|\n" + DIVIDER_GAMEBOARD +  "\n";
	}
	
	@Override
	public void showGameBoard(GameBoard gameboard) {
		String gameBoardAscii = DIVIDER_GAMEBOARD + "\n";
		for (int i=1; i < Constants.NB_ROWS_GAMEBOARD+1;i++) {
			for (int j=1; j < Constants.NB_COLS_GAMEBOARD+1;j++) {
				Position positionSearched = new Position(i,j);
				if (gameboard.board().containsKey(positionSearched)) {
					gameBoardAscii = gameBoardAscii + newTileAscii(gameboard.board().get(positionSearched));
				} else if (GameBoard.SUN_POSITIONS.contains(positionSearched)){
					gameBoardAscii = gameBoardAscii + newSpecialSquare(SquareType.SUN);
				} else if (GameBoard.MOON_POSITION.equals(positionSearched)){
					gameBoardAscii = gameBoardAscii + newSpecialSquare(SquareType.MOON);
				} else {
					gameBoardAscii = gameBoardAscii + emptySquare();
				}
			}
			gameBoardAscii = gameBoardAscii + newRowAscii();
		}
		System.out.println(gameBoardAscii);
	}
	
	public static void main(String[] args) {
		LaticeApplicationConsole console = new LaticeApplicationConsole();
		
		TileBag tileBag = new TileBag();
		
		ArrayList<Pool> pools = tileBag.splitIntoPools(2);
		
		Pool pool1 = pools.getFirst();
		Pool pool2 = pools.getFirst();
		
		Rack rack1 = new Rack();
		Rack rack2 = new Rack();
		
		rack1.initTiles(pool1);
		rack2.initTiles(pool2);
		
		System.out.println("rack 1 :\n");
		console.showRack(rack1);
		
		System.out.println("\n\nPlaying the first tile of rack 1 : \n");
		System.out.println(rack1.playTile(0));
		
		System.out.println("\n\nrack 1 :\n");
		console.showRack(rack1);
		
		System.out.println("\n\ndrawing a tile for rack 1 : \n");
		rack1.draw(pool1);
		console.showRack(rack1);
		System.out.println("\n\n");
		rack1.draw(pool1);
		
		GameBoard gameBoard = new GameBoard();
		console.showGameBoard(gameBoard);
	}
}
