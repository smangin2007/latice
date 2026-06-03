package latice.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PlayerTest {

	@Test
	void drawUntillRackIsFull_should_draw_until_5_tiles_in_rack() {
		Player player = new Player("John", new Pool());
		
		player.drawUntillRackIsFull();
		
		assertEquals(5,player.getRack().getSize());
	}

}
