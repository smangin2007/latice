package latice.model;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import latice.util.EmptyPoolException;

class PoolTest {

	@Test
	void return_false_when_catch_EmptyPoolException() {
		Pool pool = new Pool();
		
		assertThrows(EmptyPoolException.class, () -> pool.drawTile());

	}

}
