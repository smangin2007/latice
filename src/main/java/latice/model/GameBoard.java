package latice.model;

import java.util.HashMap;
import java.util.Map;

import latice.console.Console;

public class GameBoard {

	private final Map<Position, Square> board;

	public GameBoard() {
		this.board = new HashMap<>();
		initMoonSquares();
		initSunSquares();
	}

	public Map<Position, Square> board() {
		return board;
	}
	
	public void initSunSquares(){	
		for (Position pos : Constants.SUN_POSITIONS) {
			this.put(pos, new Square(SquareType.SUN));
		}
	}
	
	public void initMoonSquares(){
		for (Position pos : Constants.MOON_POSITIONS) {
			this.put(pos, new Square(SquareType.MOON));
		}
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