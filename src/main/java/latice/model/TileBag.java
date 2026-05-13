package latice.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import latice.model.tile.Tile;
import latice.model.tile.TileColor;
import latice.model.tile.TileShape;

public class TileBag {

	private List<Tile> allTiles;

	public TileBag(List<Tile> allTiles) {
		this.allTiles = allTiles;
	}
	
	public TileBag() {
		this.allTiles = new ArrayList<>();
		this.initAllTiles();
	}
	
	public void initAllTiles() {
		this.allTiles = new ArrayList<>();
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
	
	public List<Pool> splitIntoPools(Integer nbPools) {
		this.shuffle();
		ArrayList<Pool> pools = new ArrayList<>();
		
		
		for (int i=0; i < nbPools;i++) {
		 	pools.add(new Pool());
		}
		
		for (int i=0; i < allTiles.size()/nbPools;i++) {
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
