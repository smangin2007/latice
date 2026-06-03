package latice.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTest {

	Player player;
	
	
	@BeforeEach
	void cleanPlayer() {
		TileBag bag = new TileBag();
		bag.initAllTiles();
		
		player = new Player("John",bag.splitIntoPools(2).get(0));
	}
	
	@Test
	void draw_takes_the_tiles_from_the_pool_and_adds_them_to_rack() {
		
		int nbTilesPool = player.getPool().getTiles().size();
		int nbTilesRack = player.getRack().getTiles().size();
		
		assertTrue(nbTilesRack < Constants.NB_MAX_TILES_RACK);
		assertTrue(nbTilesPool > 0);
		assertTrue(player.draw());
		
		assertEquals(nbTilesPool-1,player.getPool().getTiles().size());
		assertEquals(nbTilesRack+1,player.getRack().getTiles().size());
	}
	
	@Test
	void drawUntillRackIsFull_should_draw_until_5_tiles_in_rack() {
		player.drawUntillRackIsFull();
		
		assertEquals(5,player.getRack().getSize());
	}
	
	

}
