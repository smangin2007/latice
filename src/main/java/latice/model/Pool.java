package latice.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import latice.model.tile.Tile;
import latice.util.EmptyPoolException;

public class Pool {
	private List<Tile> tiles;
	
	public Pool(List<Tile> allTiles) {
		this.tiles = allTiles;
	}

	public Pool() {
		this(new ArrayList<>());
	}

	public boolean isEmpty() {
		return tiles.isEmpty();
	}

	public void addTile(Tile tile) {
		this.tiles.add(tile);
	}
	
	public int getSize() {
		return tiles.size();
	}
	
	public Tile drawTile() throws EmptyPoolException{
        if (tiles.isEmpty()) {
            throw new EmptyPoolException("There is no tiles to draw because the pool is empty");
        }
        return tiles.removeFirst();
    }
	
	public void shuffle() {
		Collections.shuffle(tiles);
	}
	
	@Override
	public String toString() {
		return "Pool [allTiles=" + tiles + "]";
	}

	public List<Tile> getTiles() {
		return tiles;
	}

}