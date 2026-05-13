package latice.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import latice.model.tile.Tile;
import latice.model.tile.TileColor;
import latice.model.tile.TileShape;

class GameBoardTest {

	GameBoard gameBoard;
	
	private static final Tile RED_TURTLE = new Tile(TileColor.RED,TileShape.TURTLE);
	private static final Tile GREEN_TURTLE = new Tile(TileColor.GREEN,TileShape.TURTLE);
	
	private static final Position _2_4 = new Position(2, 4);
	private static final Position FIRST_POSITION = new Position(1, 1);
	private static final Position LAST_POSITION = new Position(Constants.NB_ROWS_GAMEBOARD, Constants.NB_COLS_GAMEBOARD);
	
	@BeforeEach
	void cleanGameBoards() {
		gameBoard = new GameBoard();
	}
	
	@Test
	void return_false_when_position_is_without_tile() {
		assertFalse(gameBoard.isTileAt(_2_4));
		
		assertFalse(gameBoard.isTileAt(FIRST_POSITION));
		
		assertFalse(gameBoard.isTileAt(LAST_POSITION));
	}
	
	@Test
	void the_gameBoard_is_empty_no_tiles_at_the_beginning_of_game() {
		assertTrue(gameBoard.isEmpty());
	}
	
	@Test
	void return_true_when_a_disc_is_put_at_a_free_Position() {

		Position position = _2_4;

		assertFalse(gameBoard.isTileAt(position));
		boolean discWellPut = gameBoard.put(position, RED_TURTLE);
		assertTrue(discWellPut);
		assertFalse(gameBoard.isEmpty());
		assertTrue(gameBoard.isTileAt(position));
	}

	@Test
	void return_false_when_a_tile_can_not_put_because_the_position_is_occupied() {

		Position position = _2_4;

		gameBoard.put(position, RED_TURTLE);
		assertTrue(gameBoard.isTileAt(position));

		boolean discWellPut = gameBoard.put(position, GREEN_TURTLE);
		assertFalse(discWellPut);
		assertTrue(gameBoard.isTileAt(position));
	}
	
	@Test
	void return_the_value_of_disc_at_position_when_the_position_has_a_disc() {

		gameBoard.put(_2_4, RED_TURTLE);
		assertFalse(gameBoard.isEmpty());
		Tile tile = gameBoard.tileAt(_2_4);
		assertEquals(RED_TURTLE,tile);
		assertFalse(gameBoard.isEmpty());
	}
	
	
	@Test
	void return_the_first_tile_put_in_position() {

		Position position = _2_4;

		gameBoard.put(position, RED_TURTLE);
		assertTrue(gameBoard.isTileAt(position));
		gameBoard.put(position, GREEN_TURTLE);
		assertTrue(gameBoard.isTileAt(position));
		
		assertEquals(RED_TURTLE,gameBoard.tileAt(position));
	}

	
	@Test
	void return_NO_as_value_of_tile_at_position_when_the_position_has_no_tiles() {
		assertEquals(Tile.NO, gameBoard.tileAt(FIRST_POSITION));
		
		assertEquals(Tile.NO, gameBoard.tileAt(_2_4));
		
		assertEquals(Tile.NO, gameBoard.tileAt(LAST_POSITION));
	}
	
	
	@Test
	void return_the_tile_removed_when_the_position_has_a_tile() {

		assertTrue(gameBoard.isEmpty());
		gameBoard.put(_2_4, RED_TURTLE);
		assertFalse(gameBoard.isEmpty());
		assertEquals(1, gameBoard.howManyTilesOnBoard());

		Tile tile = gameBoard.removeTileAt(_2_4);
		assertEquals(RED_TURTLE, tile);
		assertTrue(gameBoard.isEmpty());
	}
	
	@Test
	void return_NO_when_remove_a_position_where_no_tiles() {

		assertTrue(gameBoard.isEmpty());
		assertTrue(gameBoard.put(_2_4,RED_TURTLE));
		Tile tile1 = gameBoard.removeTileAt(_2_4);
		assertEquals(RED_TURTLE, tile1);
		
		assertFalse(gameBoard.isTileAt(_2_4));
		Tile tile2 = gameBoard.removeTileAt(_2_4);
		assertEquals(Tile.NO, tile2);
		assertTrue(gameBoard.isEmpty());
	}
	
	@Test
	void return_true_when_the_non_empty_board_is_clear() {
		assertTrue(gameBoard.isEmpty());
		gameBoard.put(_2_4, GREEN_TURTLE);
		assertFalse(gameBoard.isEmpty());
		
		gameBoard.clear();
		assertTrue(gameBoard.isEmpty());
	}
	
	
}
