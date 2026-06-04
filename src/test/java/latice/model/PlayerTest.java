package latice.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class PlayerTest {

	Player player;
	
	@BeforeEach
	void cleanPlayer() {
		TileBag bag = new TileBag();
		bag.initAllTiles();
		
		player = new Player("player",bag.splitIntoPools(2).get(0));
	}
	
	@Test
	void draw_takes_the_tiles_from_the_pool_and_adds_them_to_rack() {
		
		int nbTilesPool = player.getPool().getSize();
		int nbTilesRack = player.getRack().getSize();
		
		assertTrue(nbTilesRack < Constants.NB_MAX_TILES_RACK);
		assertTrue(nbTilesPool > 0);
		assertTrue(player.draw());
		
		assertEquals(nbTilesPool-1,player.getPool().getTiles().size());
		assertEquals(nbTilesRack+1,player.getRack().getTiles().size());
	}
	
	@Test
	void draw_returns_false_when_no_tiles_in_pool() {
		
		Player playerNoPool = new Player("playerNoPool",new Pool(),new Rack());
		
		assertEquals(0,playerNoPool.getPool().getSize());
		assertTrue(playerNoPool.getRack().getSize() < Constants.NB_MAX_TILES_RACK);
		
		assertFalse(playerNoPool.draw());
	}
	
	@Test
	void drawUntillRackIsFull_should_draw_until_5_tiles_in_rack() {
		player.drawUntillRackIsFull();
		
		assertEquals(Constants.NB_MAX_TILES_RACK,player.getRack().getSize());
	}
	
	@Test
	void draw_returns_false_when_rack_is_full() {
		player.drawUntillRackIsFull();
		
		assertEquals(Constants.NB_MAX_TILES_RACK,player.getRack().getSize());
		
		assertFalse(player.draw());
	}

}
