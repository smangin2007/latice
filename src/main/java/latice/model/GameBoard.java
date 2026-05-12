package latice.model;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import latice.console.Console;

public class GameBoard {

	private final Map<Position, Square> board;
	private static final Set<Position> SUN_POSITIONS = Set.of(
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
	private static final Position MOON_POSITION = new Position(5,5);

	public GameBoard() {
		this.board = new HashMap<>();
		initMoonSquares();
		initSunSquares();
	}

	public Map<Position, Square> board() {
		return board;
	}
	
	public void initSunSquares(){	
		for (Position pos : SUN_POSITIONS) {
			this.put(pos, new Square(SquareType.SUN));
		}
	}
	
	public void initMoonSquares(){
		this.put(MOON_POSITION, new Square(SquareType.MOON));
	}
	
	public boolean isSquareAt(Position position) {
		return board.get(position) != null;
	}

	public boolean isEmpty() {
		return board.isEmpty();
	}

	public boolean put(Position position, Square square) {
		if (this.isSquareAt(position)) {
			return false;
		} else {
			board.put(position, square);
			return true;
		}
	}

	public void clear() {
		board.clear();
	}

	public int howManySquaresOnBoard() {
		return board.size();
	}

	public Square squareAt(Position position) {
		return board.get(position);
	}

	public Square removeSquareAt(Position position) {
		return board.remove(position);
	}	
}