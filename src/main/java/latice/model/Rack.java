package latice.model;

import java.util.ArrayList;
import java.util.List;

public class Rack {
	private List<Tile> tiles;
	
	public void addTile(Tile tile) {
		tiles.add(tile);
	}
	
	public void removeTile(Tile tile) {
		tiles.remove(tile);
	}
	
	public boolean isEmpty() {
		return tiles.isEmpty();
	}
	
	public void clear() {
		tiles.clear();
	}
	
	public void initTiles(TileBag tileBag, int nb_Pools, int rackIndex) {
		List<ArrayList<Tile>> pools = tileBag.splitIntoPools(nb_Pools);
		this.tiles = pools.get(rackIndex);
	}
}