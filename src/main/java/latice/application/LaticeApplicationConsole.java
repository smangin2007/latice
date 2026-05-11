package latice.application;

import java.util.ArrayList;

import latice.console.Console;
import latice.model.Constants;
import latice.model.GameBoard;
import latice.model.Pool;
import latice.model.Position;
import latice.model.Rack;
import latice.model.TileBag;
import latice.model.tile.Tile;

public class LaticeApplicationConsole implements GameView{

	@Override
	public void showRack(Rack rack) {
		for (Tile tile : rack.tiles()) {
			System.out.println(tile);
		}
	}
	
	
	public String newSquareAscii(String text) {
		return "| " + text + " ";
	}
	
	public static String newRowAscii() {
		return "|\n" + Console.DIVIDER_GAMEBOARD +  "\n";
	}
	
	@Override
	public void showGameBoard(GameBoard gameboard) {
		int i;
		int j;
		String squareToAscii = Console.DIVIDER_GAMEBOARD + "\n";
		for (i=1; i < Constants.NB_ROWS_GAMEBOARD+1;i++) {
			for (j=1; j < Constants.NB_COLS_GAMEBOARD+1;j++) {
				Position positionSearched = new Position(i,j);
				if (gameboard.board().containsKey(positionSearched)) {
					squareToAscii = squareToAscii + newSquareAscii(gameboard.board().get(positionSearched).ascii());
				} else {
					squareToAscii = squareToAscii + newSquareAscii( Console.EMPTY_SQUARE);
				}
			}
			squareToAscii = squareToAscii + newRowAscii();
		}
		System.out.println(squareToAscii);
	}
	
	public static void main(String[] args) {
		System.out.println("-----------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu de latice!  --");
		System.out.println("-- développé par Thomas                            --");
		System.out.println("-- ,Sacha et Julian                                --");
		System.out.println("-----------------------------------------------------");
		
		LaticeApplicationConsole console = new LaticeApplicationConsole();
		
		TileBag tileBag = new TileBag();
		
		ArrayList<Pool> pools = tileBag.splitIntoPools(2);
		
		Pool pool1 = pools.getFirst();
		Pool pool2 = pools.getFirst();
		
		Rack rack1 = new Rack(pool1);
		Rack rack2 = new Rack(pool2);
		
		rack1.initTiles();
		rack2.initTiles();
		
		System.out.println("rack 1 :\n");
		console.showRack(rack1);
		
		System.out.println("\n\nPlaying the first tile of rack 1 : \n");
		System.out.println(rack1.playTile(0));
		
		System.out.println("\n\nrack 1 :\n");
		console.showRack(rack1);
		
		System.out.println("\n\ndrawing a tile for rack 1 : \n");
		rack1.draw();
		console.showRack(rack1);
		System.out.println("\n\n");
		rack1.draw();
		
		GameBoard gameBoard = new GameBoard();
		gameBoard.initMoonSquares();
		gameBoard.initSunSquares();
		console.showGameBoard(gameBoard);
	}

}
