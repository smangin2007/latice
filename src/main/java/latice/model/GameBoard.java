package latice.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import latice.model.tile.Tile;

public class GameBoard {

	private final Map<Position, Tile> board;
	public static final Set<Position> SUN_POSITIONS = Set.of(
		new Position(1,1),
		new Position(1,5),
		new Position(1,9),
		new Position(2,2),
		new Position(2,8),
		new Position(3,3),
		new Position(3,7),
		new Position(5,1),
		new Position(5,9),
		new Position(7,3),
		new Position(7,7),
		new Position(8,2),
		new Position(8,8),
		new Position(9,1),
		new Position(9,5),
		new Position(9,9)
	);
	public static final Position MOON_POSITION = new Position(5,5);
	
	public GameBoard(Map<Position, Tile> board) {
		this.board = board;
	}

	public GameBoard() {
		this(new HashMap<>());
	}

	public Map<Position, Tile> board() {
		return board;
	}
	
	public boolean isTileAt(Position position) {
		return board.get(position) != null;
	}

	public boolean isEmpty() {
		return board.isEmpty();
	}

	public boolean put(Position position, Tile tile) {
		if (this.isTileAt(position)) {
			return false;
		} else {
			board.put(position, tile);
			return true;
		}
	}
	
	public boolean play(Position position, Tile tile) {
		return put(position, tile);
	}

	public void clear() {
		board.clear();
	}

	public int howManyTilesOnBoard() {
		return board.size();
	}

	public Tile tileAt(Position position) {
		return board.get(position);
	}

	public Tile removeTileAt(Position position) {
		return board.remove(position);
	}	
}