package latice.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import latice.model.tile.Tile;
import latice.model.tile.TileColor;
import latice.model.tile.TileShape;

public class TileBag {

	private List<Tile> allTiles;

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
	
	public ArrayList<Pool> splitIntoPools(Integer nb_Pools) {
		this.shuffle();
		ArrayList<Pool> pools = new ArrayList<Pool>();
		
		
		for (int i=0; i < nb_Pools;i++) {
		 	pools.add(new Pool());
		}
		
		for (int i=0; i < allTiles.size()/nb_Pools;i++) {
			for (Pool pool : pools) {
				pool.addTile(allTiles.removeFirst());
			}
		}
		return pools;
	}

	public List<Tile> getAllTiles() {
		return allTiles;
	}

	
}
