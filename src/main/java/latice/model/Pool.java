package latice.model;

import java.util.List;

public class Pool {
	private List<Tile> allTiles;
	private Player player;

	public boolean isEmpty() {
		return allTiles.isEmpty();
	}

	public int getSize() {
		return allTiles.size();
	}
	
	public Tile drawTile() {
        if (allTiles.isEmpty()) {
            return null;
        }
        return allTiles.remove(0); //Remove and return the first tile from the pool
    }
	
	public void initTiles(TileBag tileBag, int nb_Pools, int poolIndex) {
		this.allTiles = tileBag.splitIntoPools(nb_Pools).get(poolIndex);
	}
}