package latice.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import latice.model.tile.Tile;
import latice.model.tile.TileColor;
import latice.model.tile.TileShape;
import latice.util.OutOfBoundsException;

class RefereeTest {
	Referee referee;
	private static final Tile RED_TURTLE = new Tile(TileColor.RED,TileShape.TURTLE);
	private static final Tile GREEN_TURTLE = new Tile(TileColor.GREEN,TileShape.TURTLE);
	private static final Tile RED_BIRD = new Tile(TileShape.BIRD,TileColor.RED);
	private static final Tile GREEN_BIRD = new Tile(TileShape.BIRD,TileColor.GREEN);

	@BeforeEach
	void cleanReferee() {
		referee = new Referee();
	}
	
	@Test
	void createPlayers_should_add_players() {
		assertTrue(referee.getPlayers().isEmpty());
		
		TileBag tileBag = new TileBag();
		List<Pool> pools = tileBag.splitIntoPools(2);
		referee.createPlayers(Arrays.asList("player1","player2"),pools);
		
		assertFalse(referee.getPlayers().isEmpty());
	}
	
	@Test
	void should_return_a_random_player() {
		referee.startGame(Arrays.asList("player1","player2"));
		
		String player = referee.chooseRandomPlayer().getName();
		
		assertTrue(player == "player1" || player == "player2");
	}

	@Test
	void should_throw_OutOfBoundsException_when_position_not_valid_in_playTile() {
		assertThrows(OutOfBoundsException.class, () -> referee.playTile(new Position(0, 1), RED_TURTLE));
		assertThrows(OutOfBoundsException.class, () -> referee.playTile(new Position(1, 0), RED_TURTLE));
		assertThrows(OutOfBoundsException.class, () -> referee.playTile(new Position(10, 0), RED_TURTLE));
		assertThrows(OutOfBoundsException.class, () -> referee.playTile(new Position(10, 1), RED_TURTLE));
		assertThrows(OutOfBoundsException.class, () -> referee.playTile(new Position(1, 10), RED_TURTLE));
		
		OutOfBoundsException exception = assertThrows(OutOfBoundsException.class, () -> referee.playTile(new Position(0, 10), RED_TURTLE));
		
		assertEquals("Position is not possible", exception.getMessage());
	}
	
	@Test
	void playTile_should_return_false_when_first_position_not_moon_position() throws OutOfBoundsException {
		assertTrue(referee.getGameBoard().isEmpty());
		
		Boolean tileIsPlayable = referee.playTile(new Position(1,1), RED_TURTLE);
		
		assertFalse(tileIsPlayable);
	}
	
	@Test
	void playTile_should_return_false_when_first_position_moon_position() throws OutOfBoundsException {
		assertTrue(referee.getGameBoard().isEmpty());
		
		Boolean tileIsPlayable = referee.playTile(GameBoard.MOON_POSITION, RED_TURTLE);
		
		assertTrue(tileIsPlayable);
	}
	
	@Test
	void playTile_should_return_true_when_position_next_to_an_identical_tile() throws OutOfBoundsException {
		referee.getGameBoard().play(GameBoard.MOON_POSITION, RED_TURTLE);
		assertFalse(referee.getGameBoard().isEmpty());
		
		assertTrue(referee.playTile(new Position(4, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(5, 4), RED_TURTLE));
		assertTrue(referee.playTile(new Position(5, 6), RED_TURTLE));
		assertTrue(referee.playTile(new Position(6, 5), RED_TURTLE));
	}
	
	@Test
	void playTile_should_return_true_when_position_next_to_a_same_shape_tile() throws OutOfBoundsException {
		referee.getGameBoard().play(GameBoard.MOON_POSITION, RED_TURTLE);
		assertFalse(referee.getGameBoard().isEmpty());
		
		assertTrue(referee.playTile(new Position(4, 5), GREEN_TURTLE));
	}
	
	@Test
	void playTile_should_return_true_when_position_next_to_a_same_color_tile() throws OutOfBoundsException {
		referee.getGameBoard().play(GameBoard.MOON_POSITION, RED_TURTLE);
		assertFalse(referee.getGameBoard().isEmpty());
		
		assertTrue(referee.playTile(new Position(5, 4), RED_BIRD));
	}
	
	@Test
	void playTile_should_return_false_when_position_next_to_a_different_tile() throws OutOfBoundsException {
		referee.getGameBoard().play(GameBoard.MOON_POSITION, RED_TURTLE);
		assertFalse(referee.getGameBoard().isEmpty());
		
		assertFalse(referee.playTile(new Position(4, 4), GREEN_BIRD));
	}
}
