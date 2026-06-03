package latice.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;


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
		referee.startGame(Arrays.asList("PlayerA","PlayerB"));
	}
	
	@Test
	void createPlayers_should_add_players() {
		
		referee.startGame(Arrays.asList("PlayerA","PlayerB"));
		
		assertFalse(referee.getPlayers().isEmpty());
	}
	
	@Test
	void should_return_a_random_player() {
		
		String player = referee.chooseRandomPlayer().getName();
		
		assertTrue(player == "PlayerA" || player == "PlayerB");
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
		referee.playTile(GameBoard.MOON_POSITION, RED_TURTLE);
		assertFalse(referee.getGameBoard().isEmpty());
		
		referee.setNbActionsLeft(100);
		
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
	
	@Test 
	void nbCycle_should_be_8_when_3_players(){
		referee.startGame(Arrays.asList("player1","player2","player3"));
		
		assertEquals(8, referee.getCyclesLeft());
	}
	
	@Test 
	void nbCycle_should_be_6_when_4_players(){
		referee.startGame(Arrays.asList("player1","player2","player3","player4"));
		
		assertEquals(6, referee.getCyclesLeft());
	}
	
	@Test
	void nextPlayer_should_be_second_if_currentplayer_is_the_first_player() {
		referee.setCurrentPlayer(referee.getPlayers().getFirst());
		
		referee.nextPlayer();
		
		assertEquals(referee.getPlayers().get(1), referee.getCurrentPlayer());
	}
	
	@Test
	void nextPlayer_should_be_first_if_currentplayer_is_the_last_player() {
		referee.setCurrentPlayer(referee.getPlayers().getLast());
		
		referee.nextPlayer();
		
		assertEquals(referee.getPlayers().get(0), referee.getCurrentPlayer());
	}
	
	@Test
	void nbCyleLeft_should_decrease_after_all_players_played() {
		
		assertEquals(2,referee.getPlayers().size());
		
		assertEquals(Constants.NB_CYCLE_2_PLAYERS,referee.getCyclesLeft());
		
		for(int i=0 ; i < referee.getPlayers().size() ; i++) {
			referee.nextPlayer();
		}
		
		assertEquals(Constants.NB_CYCLE_2_PLAYERS-1,referee.getCyclesLeft());
	}
	
	@Test
	void game_should_not_be_end_when_it_starts() {
		assertFalse(referee.isGameEnd());
	}
	
	@Test
	void game_should_be_end_when_everyone_passed_their_turn_nbCycles_times() {
		assertEquals(2,referee.getPlayers().size());
		
		assertEquals(Constants.NB_CYCLE_2_PLAYERS,referee.getCyclesLeft());
		
		for(int i=0 ; i < referee.getPlayers().size()*Constants.NB_CYCLE_2_PLAYERS ; i++) {
			referee.nextPlayer();
		}
		
		assertTrue(referee.isGameEnd());
	}
	
	@Test
	void players_should_be_sorted_by_nbPlayedTiles() {
		referee.sortPlayesrByNbPlayedTiles();
		
		int nbPlayedTilesPreviousPlayer = referee.getPlayers().getFirst().getNbPlayedTiles();
		for (Player player : referee.getPlayers()) {
			int nbPlayedTilesPlayer = referee.getPlayers().getFirst().getNbPlayedTiles();
			assertTrue(nbPlayedTilesPreviousPlayer >= nbPlayedTilesPlayer);
		}
	}
	
	@Test
	void player_cannot_playTile_if_no_actions_left() throws OutOfBoundsException {
		assertEquals(1,referee.getNbActionsLeft());
		assertTrue(referee.playTile(new Position(5,5), GREEN_BIRD));
		
		assertEquals(0,referee.getNbActionsLeft());
		assertFalse(referee.playTile(new Position(5,4), GREEN_BIRD));
	}
	
	@Test
	void player_cannot_exchange_rack_without_actions() {
		referee.setNbActionsLeft(0);
		
		assertFalse(referee.exchangeRackOfCurrentPlayer());
	}
	
	@Test
	void player_can_exchange_rack() {	
		assertTrue(referee.getNbActionsLeft() > 0);
		
		assertTrue(referee.exchangeRackOfCurrentPlayer());
	}
	
	@Test
	void player_cannot_buy_actions_without_points() {
		assertEquals(0,referee.getCurrentPlayer().getNbPoints());
		assertEquals(1,referee.getNbActionsLeft());
		
		assertFalse(referee.currentPlayerBuysAction());
		assertEquals(1,referee.getNbActionsLeft());
	}
	
	@Test
	void player_can_buy_actions_with_2_points_or_more() {
		referee.getCurrentPlayer().setNbPoints(4);
		assertEquals(1,referee.getNbActionsLeft());
		
		assertTrue(referee.currentPlayerBuysAction());
		assertEquals(2,referee.getNbActionsLeft());
		
		assertTrue(referee.currentPlayerBuysAction());
		assertEquals(3,referee.getNbActionsLeft());
		
	}
	
	@Test
	void player_should_have_1_point() throws OutOfBoundsException {
		referee.setNbActionsLeft(100);
		
		assertTrue(referee.playTile(new Position(5, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(5, 4), RED_TURTLE));
		assertTrue(referee.playTile(new Position(4, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(4, 4), RED_TURTLE));
		
		assertEquals(1,referee.getCurrentPlayer().getNbPoints());
	}
	
	@Test
	void player_should_have_2_point() throws OutOfBoundsException {
		referee.setNbActionsLeft(100);
		
		assertTrue(referee.playTile(new Position(5, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(5, 4), RED_TURTLE));
		assertTrue(referee.playTile(new Position(4, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(3, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(3, 4), RED_TURTLE));
		assertTrue(referee.playTile(new Position(4, 4), RED_TURTLE));
		
		assertEquals(2,referee.getCurrentPlayer().getNbPoints());
	}
	
	@Test
	void player_should_have_6_point() throws OutOfBoundsException {
		/* 2 from sun square and 4 from last tile placement*/
		referee.setNbActionsLeft(100);
		
		assertTrue(referee.playTile(new Position(5, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(5, 4), RED_TURTLE));
		assertTrue(referee.playTile(new Position(4, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(3, 5), RED_TURTLE));
		assertTrue(referee.playTile(new Position(3, 4), RED_TURTLE));
		assertTrue(referee.playTile(new Position(3, 3), RED_TURTLE));
		assertTrue(referee.playTile(new Position(4, 3), RED_TURTLE));
		assertTrue(referee.playTile(new Position(4, 4), RED_TURTLE));
		
		assertEquals(6,referee.getCurrentPlayer().getNbPoints());
	}
}
