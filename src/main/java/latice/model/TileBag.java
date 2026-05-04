package latice.model;

import java.util.ArrayList;
import java.util.Collections;
public class TileBag {

	private ArrayList<Tile> allTiles;

	public TileBag(ArrayList<Tile> allTiles) {
		this.allTiles = allTiles;
	}
	
	public TileBag() {
		this.allTiles = new ArrayList<Tile>();
		this.initAllTiles();
	}
	
	public void initAllTiles() {
		this.allTiles = new ArrayList<Tile>();
		for (TileColor color : TileColor.values()) {
			for (TileShape shape : TileShape.values()) {
				allTiles.add(new Tile(shape,color));
				allTiles.add(new Tile(shape,color));
			}
		}
	}
	
	public void shuffle() {
		Collections.shuffle(allTiles);
	}
	
	public ArrayList<ArrayList<Tile>> splitIntoPools(Integer nb_Pools) {
		this.shuffle();
		ArrayList<ArrayList<Tile>> pools = new ArrayList<ArrayList<Tile>>();
		
		int i;
		for (i=0; i < nb_Pools;i++) {
		 	pools.add(new ArrayList<Tile>());
		}
		
		for (i=0; i < allTiles.size()/nb_Pools;i++) {
			for (ArrayList<Tile> pool : pools) {
				pool.add(allTiles.removeFirst());
			}
		}
		return pools;
	}

	public ArrayList<Tile> getAllTiles() {
		return allTiles;
	}

	
}
