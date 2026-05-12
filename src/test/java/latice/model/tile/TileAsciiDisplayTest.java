package latice.model.tile;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class TileAsciiDisplayTest {

	private static final Tile RED_TURTLE = new Tile(TileColor.RED,TileShape.TURTLE);
	
	@Test
	void test() {
		assertEquals("\033[38;2;0;87;87");
	}

}
