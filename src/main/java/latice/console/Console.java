package latice.console;

import latice.model.Constants;
import latice.model.GameBoard;
import latice.model.Position;
import latice.model.Rack;
import latice.model.tile.Tile;

public class Console {

	public static final String HORIZONTAL_LINE = "--------------------------------------------";
	
	public static final String DIVIDER_GAMEBOARD = "-------------------------------------------";
	public static final String EMPTY_SQUARE = "\033[8m\u26a0\033[28m";
	
	public static void message(String text) {		
		 System.out.println("\n" + "TESTING METHOD : " + text + "\n");
	}

	public static void title(String text) {
		System.out.println("");
		System.out.println(HORIZONTAL_LINE);
		System.out.println(text);
		System.out.println(HORIZONTAL_LINE);
		System.out.println("");
	}

	public static void showRack(Rack rack) {
		for (Tile tile : rack.tiles()) {
			System.out.println(tile);
		}
	}
	
	
	public static String newSquareAscii(String text) {
		return "| " + text + " ";
	}
	
	public static String newRowAscii() {
		return "|\n" + Console.DIVIDER_GAMEBOARD +  "\n";
	}
	
	public static void gameBoardToAscii(GameBoard gameboard) {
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

}