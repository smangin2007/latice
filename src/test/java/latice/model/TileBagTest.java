package latice.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import latice.model.tile.Tile;

class TileBagTest {
	
	TileBag bag;
	
	@BeforeEach
	void cleanGameBoards() {
		bag = new TileBag();
	}
	
	@Test
	void shuffle_returns_different_tile_placements() {
		List<Tile> tilesBefore = new ArrayList<>(bag.getAllTiles());
		
		assertEquals(bag.getAllTiles(),tilesBefore);
		bag.shuffle();
		
		assertNotEquals(bag.getAllTiles(),tilesBefore);
	}
	
	@Test
	void splitIntoPools_creates_correct_number_of_pools_and_tiles_and_empties_bag() {
	    TileBag bag = new TileBag();
	    int nbPools = 4;
	    int expectedTilesPerPool = bag.getAllTiles().size() / nbPools;
	    
	    List<Pool> pools = bag.splitIntoPools(nbPools);
	    
	    assertEquals(nbPools, pools.size());
	    for (Pool pool : pools) {
	        assertEquals(expectedTilesPerPool, pool.getSize());
	    }
	    
	    assertTrue(bag.getAllTiles().isEmpty());
	}

}
