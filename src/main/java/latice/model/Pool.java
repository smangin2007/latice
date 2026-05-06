package latice.model;

import java.util.ArrayList;
import java.util.List;

public class Pool {
	private List<Tile> allTiles;
	
	public Pool(ArrayList<Tile> allTiles) {
		this.allTiles = allTiles;
	}
	
	public Pool() {
		this.allTiles = new ArrayList<Tile>();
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
	
	public Tile drawTile() {
		//TODO refacto into exception
        if (allTiles.isEmpty()) {
            return null;
        }
        return allTiles.removeFirst();
    }
	
	//public void initTiles(TileBag tileBag, int nb_Pools, int poolIndex) {
	//	this.allTiles = tileBag.splitIntoPools(nb_Pools).get(poolIndex);
	//

}