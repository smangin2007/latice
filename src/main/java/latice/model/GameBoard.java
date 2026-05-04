package latice.model;

import java.util.HashMap;
import java.util.Map;

public class GameBoard {

	private final Map<Position, Square> board;

		public GameBoard() {
			this.board = new HashMap<>();
		}

		public Map<Position, Square> discs() {
			return board;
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


