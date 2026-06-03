package latice.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import latice.model.tile.Tile;
import latice.model.tile.TileColor;
import latice.model.tile.TileShape;
import latice.util.EmptyPoolException;

class RackTest {
	
	private static final Tile RED_TURTLE = new Tile(TileColor.RED,TileShape.TURTLE);
	Rack rack;
	
	@BeforeEach
	void cleanRack() {
		rack = new Rack();
	}
	
	@Test
	void rack_should_be_empty_at_start_and_clear_method(){
		assertTrue(rack.isEmpty());
		
		rack.addTile(RED_TURTLE);
		assertFalse(rack.isEmpty());
		
		rack.clear();
		assertTrue(rack.isEmpty());
	}
	
	@Test
	void rack_should_be_empty_after_removeTile_with_one_tile() {
		assertTrue(rack.isEmpty());
		
		rack.addTile(RED_TURTLE);
		assertFalse(rack.isEmpty());
		
		rack.removeTile(RED_TURTLE);
		assertTrue(rack.isEmpty());
	}
	
	@Test
	void should_catch_EmptyPoolException() {
		Pool pool = new Pool();
		Rack rack = new Rack();
		
		assertFalse(rack.draw(pool));
	}
}
