package latice.application;

import java.util.ArrayList;

import latice.model.TileBag;
import latice.console.Console;
import latice.model.GameBoard;
import latice.model.Pool;
import latice.model.Rack;

public class LaticeApplicationConsole {

	public static void main(String[] args) {
		System.out.println("-----------------------------------------------------");
		System.out.println("-- Bienvenue dans notre magnifique jeu de lattice! --");
		System.out.println("-- développé par Thomas                            --");
		System.out.println("-- et par Sacha et Julian                          --");
		System.out.println("-----------------------------------------------------");
		
		TileBag tileBag = new TileBag();
		
		ArrayList<Pool> pools = tileBag.splitIntoPools(2);
		
		Pool pool1 = pools.getFirst();
		Pool pool2 = pools.getFirst();
		
		Rack rack1 = new Rack(pool1);
		Rack rack2 = new Rack(pool2);
		
		rack1.initTiles();
		rack2.initTiles();
		
		System.out.println("rack 1 :\n");
		Console.showRack(rack1);
		
		System.out.println("\n\nPlaying the first tile of rack 1 : \n");
		System.out.println(rack1.playTile(0));
		
		System.out.println("\n\nrack 1 :\n");
		Console.showRack(rack1);
		
		System.out.println("\n\ndrawing a tile for rack 1 : \n");
		rack1.draw();
		Console.showRack(rack1);
		System.out.println("\n\n");
		rack1.draw();
		
		GameBoard gameBoard = new GameBoard();
		gameBoard.initMoonSquares();
		gameBoard.initSunSquares();
		Console.gameBoardToAscii(gameBoard);
	}

}
