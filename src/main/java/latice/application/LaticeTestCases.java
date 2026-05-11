package latice.application;

import java.util.ArrayList;

import latice.console.Console;
import latice.model.GameBoard;
import latice.model.Pool;
import latice.model.Position;
import latice.model.Rack;
import latice.model.Square;
import latice.model.SquareType;
import latice.model.TileBag;
import latice.model.tile.Tile;
import latice.model.tile.TileColor;
import latice.model.tile.TileShape;


public class LaticeTestCases {

	public static void main(String[] args) {
		testTileTileShapeTileColor();
		testTileBag();
		testPool();
		testRack();
		testGameBoard();
		testSquareSquareType();
		testPosition();
	}
	
	public static void testTileTileShapeTileColor() {
		Console.title("Test Tile, TileShape and TileColor");
		
		Console.message("Tile(TileShape shape, TileColor color) / TileColor / TileShape");
		Tile featherYellow = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		Tile dolphinRed = new Tile(TileShape.DOLPHIN,TileColor.RED);
		Tile featherMagenta = new Tile(TileShape.FEATHER,TileColor.MAGENTA);
		Tile turtleYellow = new Tile(TileShape.TURTLE,TileColor.YELLOW);
		Tile featherYellow2 = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		
		Console.message("getShape() / getColor() / toString()");
		System.out.println(featherYellow.getShape());
		System.out.println(featherYellow.getColor());
		System.out.println(featherYellow);
		
		Console.message("ascii()");
		System.out.println(featherYellow.getShape().ascii());
		System.out.println(featherYellow.getColor().ascii());
		
		Console.message("matches(Tile other)");
		System.out.println(featherYellow.matches(dolphinRed));//false
		System.out.println(featherYellow.matches(featherYellow2)); //true
		System.out.println(featherYellow.matches(featherMagenta)); //true
		System.out.println(featherYellow.matches(turtleYellow)); //true
	}
	
	public static void testTileBag() {
		Console.title("Test TileBag");
		
		Console.message("TileBag(ArrayList<Tile> allTiles)");
		ArrayList<Tile> allTiles = new ArrayList<>();
		TileBag tileBagTest = new TileBag(allTiles);
		
		Console.message("TileBag()");
		TileBag bag = new TileBag();
		
		Console.message("initAllTiles()");
		bag.initAllTiles();
		
		Console.message("getAllTiles()");
		System.out.println(bag.getAllTiles());
		
		Console.message("shuffle()");
		bag.shuffle();
		
		System.out.println(bag.getAllTiles());		
		
		Console.message("splitIntoPools(Integer nb_Pools)");
		ArrayList<Pool> pools = bag.splitIntoPools(2);		
		for (Pool pool : pools)
			System.out.println(pool);
				
		ArrayList<Pool> poolsFour= bag.splitIntoPools(4);		
		for (Pool pool : poolsFour) {
			System.out.println(pool);
		}

	}
	
	public static void testPool() {
		Console.title("Test Pool");
		
		Console.message("Pool(ArrayList<Tile> allTiles)");
		ArrayList<Tile> allTiles = new ArrayList<>();
		Pool poolTest = new Pool(allTiles);
		
		Console.message("Pool()");
		Pool pool = new Pool();
		Tile featherYellow = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		
		Console.message("isEmpty()");
		System.out.println(pool.isEmpty()); //true
		pool.addTile(featherYellow);
		System.out.println(pool.isEmpty()); //false
		
		Console.message("getSize()");
		System.out.println(pool.getSize());
		
		Console.message("addTile(Tile tile)");
		pool.addTile(featherYellow);
		System.out.println(pool.getSize());
		
		Console.message("drawTile()");
		System.out.println(pool.drawTile());
		System.out.println(pool.getSize());
	}
	
	public static void testRack() {
		Console.title("Test Rack");
		
		Console.message("Rack(ArrayList<Tile> tiles, Pool pool)");
		ArrayList<Tile> allTiles = new ArrayList<>();
		Pool poolTest = new Pool(allTiles);
		Rack rackTest = new Rack(allTiles,poolTest);
		
		Console.message("Rack(Pool pool)");
		Pool pool = new Pool();
		Rack rack = new Rack(pool);
		Tile featherYellow = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		
		Console.message("isEmpty()");
		System.out.println(rack.isEmpty());//true
		
		Console.message("initTiles()");
		rack.initTiles();
		System.out.println(rack.isEmpty());//false
		System.out.println(rack); 
		
		Console.message("clear()");
		rack.clear();
		
		Console.message("addTile(Tile tile)");
		rack.addTile(featherYellow);
		System.out.println(rack);
		
		Console.message("removeTile(Tile tile)");
		rack.removeTile(featherYellow);
		System.out.println(rack);
	}
	
	public static void testGameBoard() {
		Console.title("Test GameBoard");
		
		Console.message("GameBoard()");
		GameBoard gameBoard = new GameBoard();
		Position position = new Position(1, 2);
		
		Console.message("initSunSquares()");
		gameBoard.initSunSquares();
		
		
		Console.message("initMoonSquares()");
		gameBoard.initMoonSquares();
		
		Console.message("board()");
		System.out.println(gameBoard.board());
		
		Console.message("isSquareAt(Position position)");
		System.out.println(gameBoard.isSquareAt(new Position(1,1))); //true
		System.out.println(gameBoard.isSquareAt(position)); //false
		
		Console.message("put(Position position, Square square)");
		gameBoard.put(position,new Square(SquareType.NORMAL));
		
		Console.message("howManySquaresOnBoard()");
		System.out.println(gameBoard.howManySquaresOnBoard());
		
		Console.message("squareAt(Position position)");
		System.out.println(gameBoard.squareAt(position));
		
		Console.message("removeSquareAt(Position position)");
		System.out.println(gameBoard.removeSquareAt(position));
		System.out.println(gameBoard.howManySquaresOnBoard());
		
		Console.message("isEmpty()");
		System.out.println(gameBoard.isEmpty());//false
		
		Console.message("clear()");
		gameBoard.clear();
		System.out.println(gameBoard.isEmpty());//true
	}
	
	public static void testSquareSquareType() {
		Console.title("Test Square");
		
		Console.message("Square(SquareType type, Tile tile)");
		Tile featherYellow = new Tile(TileShape.FEATHER,TileColor.YELLOW);
		Square normal = new Square(SquareType.NORMAL,featherYellow);
		
		Console.message("Square(SquareType type)");
		Square sun = new Square(SquareType.SUN);
		Square moon = new Square(SquareType.MOON);
		
		Console.message("ascii()");
		System.out.println(normal.ascii());
		System.out.println(sun.ascii());
		System.out.println(moon.ascii());
		
		Console.message("getType()");
		System.out.println(normal.getType());
		System.out.println(sun.getType());
		System.out.println(moon.getType());
		
		Console.message("getTile()");
		System.out.println(normal.getTile());
		System.out.println(sun.getTile());
		
		Console.message("placeTile(Tile tile)");
		sun.placeTile(featherYellow);
		System.out.println(sun.getTile());
		
	}
		
	public static void testPosition() {
		Console.title("Test Position");

		Console.message("Constructor and getters");
		Position pos1 = new Position(2, 3);
		System.out.println(pos1.row() == 2); // true
		System.out.println(pos1.column() == 3); // true
		System.out.println(pos1.row() == 3); // false
		System.out.println(pos1.column() == 2); //false

		Console.message("toString()");
		System.out.println(pos1.toString().equals("2,3")); // true
		System.out.println(pos1.toString().equals("3,2")); // false

		Console.message("equals()");
		Position pos2 = new Position(2, 3);
		Position pos3 = new Position(3, 2);
		System.out.println(pos1.equals(pos2)); // true
		System.out.println(pos1.equals(pos3)); // false
		System.out.println(pos1.equals(null)); // false
		System.out.println(pos1.equals("not a Position")); // false
		
		Console.message("hashCode()");
		System.out.println(pos1.hashCode() == pos2.hashCode()); // true
		System.out.println(pos1.hashCode() == pos3.hashCode()); // false
		
	}
}
