package latice.model.tile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TileTest {

	private static final Tile RED_TURTLE = new Tile(TileColor.RED,TileShape.TURTLE);
	private static final Tile GREEN_TURTLE = new Tile(TileColor.GREEN,TileShape.TURTLE);
	private static final Tile GREEN_BIRD = new Tile(TileShape.BIRD,TileColor.GREEN);
	private static final Tile RED_BIRD = new Tile(TileShape.BIRD,TileColor.RED);
	
	@Test
	void getter_shape_returns_correct_value() {
		assertEquals(RED_TURTLE.getShape(), TileShape.TURTLE);
		
		assertEquals(GREEN_TURTLE.getShape(), TileShape.TURTLE);
		
		assertEquals(GREEN_BIRD.getShape(), TileShape.BIRD);
		
		assertFalse(RED_TURTLE.getShape().equals(TileShape.DOLPHIN));
	}
	
	@Test
	void getter_color_returns_correct_value() {
		assertEquals(RED_TURTLE.getColor(), TileColor.RED);
		
		assertEquals(GREEN_TURTLE.getColor(), TileColor.GREEN);
		
		assertEquals(GREEN_BIRD.getColor(), TileColor.GREEN);
		
		assertFalse(RED_TURTLE.getColor().equals(TileColor.MAGENTA));
	}
	
	@Test
	void matches_shape_returns_true_when_same_shape() {
		assertTrue(RED_TURTLE.matcheShape(GREEN_TURTLE));
		assertTrue(GREEN_BIRD.matcheShape(RED_BIRD));
	}	
	
	@Test
	void matches_shape_returns_false_when_not_the_same_shape() {
		assertFalse(RED_TURTLE.matcheShape(RED_BIRD));
		assertFalse(RED_TURTLE.matcheShape(GREEN_BIRD));
		assertFalse(GREEN_TURTLE.matcheShape(RED_BIRD));
		assertFalse(GREEN_TURTLE.matcheShape(GREEN_BIRD));
	}
	
	@Test
	void matches_color_returns_true_when_same_color() {
		assertTrue(RED_TURTLE.matcheColor(RED_BIRD));
		assertTrue(GREEN_BIRD.matcheColor(GREEN_TURTLE));
	}	
	
	@Test
	void matches_color_returns_false_when_not_the_same_color() {
		assertFalse(GREEN_BIRD.matcheColor(RED_BIRD));
		assertFalse(GREEN_BIRD.matcheColor(RED_TURTLE));
		assertFalse(GREEN_TURTLE.matcheColor(RED_BIRD));
		assertFalse(GREEN_TURTLE.matcheColor(RED_TURTLE));
	}
	

}
