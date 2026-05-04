package latice.application;

import java.util.ArrayList;

import latice.model.Pool;
import latice.model.Rack;
import latice.model.Tile;
import latice.model.TileBag;
import latice.model.TileColor;
import latice.model.TileShape;

public class LaticeTestCases {

	public static void main(String[] args) {
		System.out.println("-------------------------------");
		System.out.println("------ Test Tile, TileShape and TileColor ------");
		System.out.println("-------------------------------");
		
		//Creating tiles
		System.out.println("------ Tile(TileShape shape, TileColor color) / TileColor / TileShape ------");
		Tile featherYellow = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		
		Tile dolphinRed = new Tile(TileShape.DOLPHIN,TileColor.RED);
		Tile featherMagenta = new Tile(TileShape.FEATHER,TileColor.MAGENTA);
		Tile turtleYellow = new Tile(TileShape.TURTLE,TileColor.YELLOW);
		Tile featherYellow2 = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		
		
		//Methods of Tile
		System.out.println("------ getShape() / getColor() / toString() ------");
		System.out.println(featherYellow.getShape());
		System.out.println(featherYellow.getColor());
		System.out.println(featherYellow);
		
		//Tests of method Matches from Tile
		System.out.println("------ matches(Tile other) ------");
		//false
		System.out.println(featherYellow.matches(dolphinRed));
		//true
		System.out.println(featherYellow.matches(featherYellow2)); //same
		System.out.println(featherYellow.matches(featherMagenta)); //same shape
		System.out.println(featherYellow.matches(turtleYellow)); //same color

		
		
		
		
		
		
		
		System.out.println("\n-------------------------------");
		System.out.println("------ Test TileBag      ------");
		System.out.println("-------------------------------\n");
		//Creating bag
		System.out.println("------ TileBag() ------");
		TileBag bag = new TileBag();
		
		//Methods of TileBag
		System.out.println("------ initAllTiles() ------");
		bag.initAllTiles();
		System.out.println("------ getAllTiles() ------");
		System.out.println(bag.getAllTiles());
		
		System.out.println("------ shuffle() ------");
		bag.shuffle();
		System.out.println(bag.getAllTiles());		
		
		
		//splitting TileBag into 2 pools
		System.out.println("------ splitIntoPools(Integer nb_Pools) ------");
		ArrayList<Pool> pools = bag.splitIntoPools(2);
		
		for (Pool pool : pools)
			System.out.println(pool);
				
		//splitting TileBag into 4 pools
		ArrayList<Pool> poolsFour= bag.splitIntoPools(4);
		
		for (Pool pool : poolsFour) {
			System.out.println(pool);
		}
	
		System.out.println("-------------------------------");
		System.out.println("------ Test Pool ------");
		System.out.println("-------------------------------");
		//Methods of Pool
		System.out.println("------ Pool() ------");
		Pool pool1 = new Pool();
		
		System.out.println("------ isEmpty() ------");
		System.out.println(pool1.isEmpty()); //is empty
		
		pool1 = pools.getFirst();
		System.out.println(pool1.isEmpty()); //is not empty
		
		Pool pool2 = pools.getFirst();
		
		System.out.println("------ getSize() ------");
		System.out.println(pool1.getSize());
		
		System.out.println("------ addTile(Tile tile) ------");
		pool1.addTile(featherYellow);
		System.out.println(pool1.getSize());
		
		System.out.println("------ drawTile() ------");
		System.out.println(pool1.drawTile());
		System.out.println(pool1.getSize());
		
		System.out.println("-------------------------------");
		System.out.println("------ Test Rack ------");
		System.out.println("-------------------------------");
		//methods of Rack
		System.out.println("------ Rack(Pool pool)) ------");
		Rack rack1 = new Rack(pool1);
		Rack rack2 = new Rack(pool2);
		
		System.out.println("------ isEmpty() ------");
		System.out.println(rack1.isEmpty());//is empty
		
		System.out.println("------ initTiles() ------");
		rack1.initTiles();
		rack2.initTiles();
		
		System.out.println(rack1.isEmpty());//is not empty
		
		System.out.println(rack1); 
		System.out.println(rack2);
		
		System.out.println("------ clear() ------");
		rack1.clear();
		
		System.out.println("------ addTile(Tile tile) ------");
		rack1.addTile(featherYellow);
		System.out.println(rack1);
		
		System.out.println("------ removeTile(Tile tile) ------");
		rack1.removeTile(featherYellow2);
		System.out.println(rack1);
	}

}
