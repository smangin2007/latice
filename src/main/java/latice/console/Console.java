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

}