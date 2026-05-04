package latice.application;

import java.util.ArrayList;

import latice.model.Tile;
import latice.model.TileBag;
import latice.model.TileColor;
import latice.model.TileShape;

public class LaticeTestCases {

	public static void main(String[] args) {
		System.out.println("-------------------------------");
		System.out.println("Test Tile, TileShape and TileColor");
		System.out.println("-------------------------------");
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
		
		
		System.out.println("-------------------------------");
		
		//Tests of method Matches from Tile
		
		//false
		System.out.println(featherYellow.matches(dolphinRed));
		//true
		System.out.println(featherYellow.matches(featherYellow2)); //same
		System.out.println(featherYellow.matches(featherMagenta)); //same shape
		System.out.println(featherYellow.matches(turtleYellow)); //same color

		System.out.println("-------------------------------");
		System.out.println("Test TileBag");
		System.out.println("-------------------------------");
		//Creating bag
		TileBag bag = new TileBag();
		
		//Methods of TileBag
		bag.initAllTiles();
		System.out.println(bag.getAllTiles());
		
		bag.shuffle();
		System.out.println(bag.getAllTiles());		
		
		System.out.println("-------------------------------");
		
		//splitting TileBag into 2 pools
		ArrayList<ArrayList<Tile>> pools = bag.splitIntoPools(2);
		
		for (ArrayList<Tile> pool : pools)
			System.out.println(pool);
		
		System.out.println("-------------------------------");
		
		//splitting TileBag into 4 pools
		ArrayList<ArrayList<Tile>> poolsFour= bag.splitIntoPools(4);
		
		for (ArrayList<Tile> pool : poolsFour)
			System.out.println(pool);
	}

}
