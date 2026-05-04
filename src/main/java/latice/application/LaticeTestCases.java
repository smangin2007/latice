package latice.application;

import latice.model.Tile;
import latice.model.TileColor;
import latice.model.TileShape;

public class LaticeTestCases {

	public static void main(String[] args) {
		//Creating tiles
		Tile featherYellow = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		
		Tile dolphinRed = new Tile(TileShape.DOLPHIN,TileColor.RED);
		Tile featherMagenta = new Tile(TileShape.FEATHER,TileColor.MAGENTA);
		Tile turtleYellow = new Tile(TileShape.TURTLE,TileColor.YELLOW);
		Tile featherYellow2 = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		
		//Methods of Tile
		System.out.println(featherYellow.getShape());
		System.out.println(featherYellow.getColor());
		System.out.println(featherYellow);
		
		//Tests of method Matches from Tile
		
		//false
		System.out.println(featherYellow.matches(dolphinRed));
		//true
		System.out.println(featherYellow.matches(featherYellow2)); //same
		System.out.println(featherYellow.matches(featherMagenta)); //same shape
		System.out.println(featherYellow.matches(turtleYellow)); //same color
	}

}
