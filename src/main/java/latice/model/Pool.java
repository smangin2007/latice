package latice.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import latice.model.tile.Tile;
import latice.util.EmptyPoolException;

public class Pool {
	private List<Tile> allTiles;
	
	public Pool(List<Tile> allTiles) {
		this.allTiles = allTiles;
	}

	public Pool() {
		this(new ArrayList<>());
	}

	public boolean isEmpty() {
		return allTiles.isEmpty();
	}

	public void addTile(Tile tile) {
		this.allTiles.add(tile);
	}
	
	public int getSize() {
		return allTiles.size();
	}
	
	public Tile drawTile() throws EmptyPoolException{
        if (allTiles.isEmpty()) {
            throw new EmptyPoolException("There is no tiles to draw because the pool is empty");
        }
        return allTiles.removeFirst();
    }
	
	public void shuffle() {
		Collections.shuffle(allTiles);
	}
	
	@Override
	public String toString() {
		return "Pool [allTiles=" + allTiles + "]";
	}

	public List<Tile> getAllTiles() {
		return allTiles;
	}

}