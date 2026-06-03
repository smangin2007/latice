package latice.model;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import latice.util.EmptyPoolException;

class PoolTest {

	Pool pool;
	
	@BeforeEach
	void cleanPool() {
		pool = new Pool();
	}
	@Test
	void return_false_when_catch_EmptyPoolException() {	
		assertThrows(EmptyPoolException.class, () -> pool.drawTile());
	}

	@Test
	void pool_is_empty_when_created() {
		assertTrue(pool.isEmpty());
	}
}
