package latice.model;

import java.util.ArrayList;
import java.util.List;

import latice.model.tile.Tile;
import latice.util.EmptyPoolException;

public class Rack {
	private List<Tile> tiles;
	
	
	public Rack(List<Tile> tiles) {
		this.tiles = tiles;
	}

	public Rack() {
		this(new ArrayList<>());
	}
	
	public void addTile(Tile tile) {
		tiles.add(tile);
	}
	
	public void removeTile(Tile tile) {
		tiles.remove(tile);
	}
	
	public boolean draw(Pool pool) {
		if (this.tiles.size() < Constants.NB_MAX_TILES_RACK) {
			try {
				this.tiles.add(pool.drawTile());
				return true;
			} catch (EmptyPoolException e){
				System.out.println(e.getMessage());
				return false;
			}
			
		} 
		return false;		
	}
	
	
	public boolean isEmpty() {
		return tiles.isEmpty();
	}
	
	public void clear() {
		tiles.clear();
	}
	
	public void initTiles(Pool pool) {
		drawUntillFull(pool);
	}
	
	public void drawUntillFull(Pool pool) {
		boolean succesfulDraw = draw(pool);
		while (succesfulDraw) {
			succesfulDraw = draw(pool);
		}
	}
	
	public List<Tile> getTiles(){
		return tiles;
	}

	@Override
	public String toString() {
		return "Rack [tiles=" + tiles + "]";
	}
	
	public Integer getSize() {
		return tiles.size();
	}
	
	
}