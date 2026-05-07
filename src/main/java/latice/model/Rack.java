package latice.model;

import java.util.ArrayList;
import java.util.List;

import latice.model.tile.Tile;

public class Rack {
	private List<Tile> tiles;
	private Pool pool;
	
	public Rack(ArrayList<Tile> tiles, Pool pool) {
		this.tiles = tiles;
		this.pool = pool;
	}

	public Rack(Pool pool) {
		this.tiles = new ArrayList<Tile>();
		this.pool = pool;
	}
	
	public void addTile(Tile tile) {
		tiles.add(tile);
	}
	
	public void removeTile(Tile tile) {
		tiles.remove(tile);
	}
	
	public Tile playTile(Integer index) {
		//TODO add exception for index 
		Tile tile = tiles.get(index);
		this.removeTile(tile);
		return tile;
	}
	
	public boolean isEmpty() {
		return tiles.isEmpty();
	}
	
	public void clear() {
		tiles.clear();
	}
	
	public void initTiles() {
		int i;
		for (i=0 ; i< Constants.NB_MAX_TILES_RACK ; i++) {
			this.addTile(pool.drawTile());
		}
	}
	
	public List<Tile> tiles(){
		return tiles;
	}

	@Override
	public String toString() {
		return "Rack [tiles=" + tiles + ", pool=" + pool + "]";
	}
	
	
}