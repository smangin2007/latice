package latice.model.tile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

class TileTest {

	private static final Tile RED_TURTLE = new Tile(TileColor.RED,TileShape.TURTLE);
	private static final Tile GREEN_TURTLE = new Tile(TileColor.GREEN,TileShape.TURTLE);
	private static final Tile GREEN_BIRD = new Tile(TileShape.BIRD,TileColor.GREEN);
	
	@Test
	void getter_shape_returns_correct_value() {
		assertEquals(RED_TURTLE.getShape(), TileShape.TURTLE);
		
		assertEquals(GREEN_TURTLE.getShape(), TileShape.TURTLE);
		
		assertEquals(GREEN_BIRD.getShape(), TileShape.BIRD);
		
		assertFalse(RED_TURTLE.getShape().equals(TileShape.DOLPHIN));
	}
	
	
	void getter_color_returns_correct_value() {
		assertEquals(RED_TURTLE.getColor(), TileColor.RED);
		
		assertEquals(GREEN_TURTLE.getColor(), TileColor.GREEN);
		
		assertEquals(GREEN_BIRD.getColor(), TileColor.GREEN);
		
		assertFalse(RED_TURTLE.getColor().equals(TileColor.MAGENTA));
	}
	

}
