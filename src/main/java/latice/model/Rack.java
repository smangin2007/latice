package latice.model;

import java.util.ArrayList;
import java.util.List;

import latice.console.Console;
import latice.model.tile.Tile;

public class Rack {
	private List<Tile> tiles;
	
	
	public Rack(ArrayList<Tile> tiles) {
		this.tiles = tiles;
	}

	public Rack() {
		this.tiles = new ArrayList<Tile>();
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
	
	public void draw(Pool pool) {
		//TODO add a proper exception
		//TODO add exception for no tiles pool
		if (this.tiles.size() < Constants.NB_MAX_TILES_RACK) {
			try {
				this.tiles.add(pool.drawTile());
			} catch (Exception e){
				System.out.println(e.getMessage());
			}
			
		} else {
			System.out.println("The rack already has 5 tiles");
		}
	}
	
	
	public boolean isEmpty() {
		return tiles.isEmpty();
	}
	
	public void clear() {
		tiles.clear();
	}
	
	public void initTiles(Pool pool) {
		for (int i=0 ; i< Constants.NB_MAX_TILES_RACK ; i++) {
			this.addTile(pool.drawTile());
		}
	}
	
	public List<Tile> tiles(){
		return tiles;
	}

	@Override
	public String toString() {
		return "Rack [tiles=" + tiles + "]";
	}
	
	
}