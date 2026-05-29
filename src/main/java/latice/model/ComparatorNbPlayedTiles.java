package latice.model;

import java.util.Comparator;

public class ComparatorNbPlayedTiles implements Comparator<Player> {

	@Override
	public int compare(Player player1,Player player2) {
		return player2.getNbPlayedTiles() - player1.getNbPlayedTiles();
	}
	
}
