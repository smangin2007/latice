package latice.model;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RefereeTest {
	Referee referee;
	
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

}
