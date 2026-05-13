package latice.model.tile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TileTest {

	private static final Tile RED_TURTLE = new Tile(TileColor.RED,TileShape.TURTLE);
	private static final Tile GREEN_TURTLE = new Tile(TileColor.GREEN,TileShape.TURTLE);
	private static final Tile GREEN_BIRD = new Tile(TileShape.BIRD,TileColor.GREEN);
	private static final Tile RED_BIRD = new Tile(TileShape.BIRD,TileColor.RED);
	
	@Test
	void getter_shape_returns_correct_value() {
		assertEquals(TileShape.TURTLE,RED_TURTLE.getShape());
		
		assertEquals(TileShape.TURTLE,GREEN_TURTLE.getShape());
		
		assertEquals(TileShape.BIRD,GREEN_BIRD.getShape());
		
		assertNotEquals(TileShape.DOLPHIN,RED_TURTLE.getShape());
	}
	
	@Test
	void getter_color_returns_correct_value() {
		assertEquals(TileColor.RED,RED_TURTLE.getColor());
		
		assertEquals(TileColor.GREEN,GREEN_TURTLE.getColor());
		
		assertEquals(TileColor.GREEN,GREEN_BIRD.getColor());
		
		assertNotEquals(TileColor.MAGENTA,RED_TURTLE.getColor());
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
	
	@Test 
	void return_true_when_shape_or_color_is_the_same_as_an_another_tile(){
		assertTrue(GREEN_BIRD.matches(GREEN_TURTLE));
		assertTrue(GREEN_BIRD.matches(RED_BIRD));
		
		assertTrue(RED_TURTLE.matches(RED_BIRD));
		assertTrue(RED_TURTLE.matches(GREEN_TURTLE));
	}
	
	
	@Test 
	void return_false_when_shape_or_color_is_the_different_from_another_tile(){
		assertFalse(GREEN_BIRD.matches(RED_TURTLE));
		
		assertFalse(RED_TURTLE.matches(GREEN_BIRD));
	}
	

	@Test 
	void return_true_when_its_the_same_tile(){
		assertTrue(GREEN_BIRD.matches(GREEN_BIRD));
	}
}
