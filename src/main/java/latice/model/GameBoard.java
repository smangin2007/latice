package latice.model;

import java.util.HashMap;
import java.util.Map;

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
			//TODO refacto enum ? set ?
			this.put(new Position(1,1), new Square(SquareType.SUN));
			this.put(new Position(1,5), new Square(SquareType.SUN));
			this.put(new Position(1,9), new Square(SquareType.SUN));
			this.put(new Position(2,2), new Square(SquareType.SUN));
			this.put(new Position(2,8), new Square(SquareType.SUN));
			this.put(new Position(3,3), new Square(SquareType.SUN));
			this.put(new Position(3,7), new Square(SquareType.SUN));
			this.put(new Position(5,1), new Square(SquareType.SUN));
			this.put(new Position(5,9), new Square(SquareType.SUN));
			this.put(new Position(7,3), new Square(SquareType.SUN));
			this.put(new Position(7,7), new Square(SquareType.SUN));
			this.put(new Position(8,2), new Square(SquareType.SUN));
			this.put(new Position(8,8), new Square(SquareType.SUN));
			this.put(new Position(9,1), new Square(SquareType.SUN));
			this.put(new Position(9,5), new Square(SquareType.SUN));
			this.put(new Position(9,9), new Square(SquareType.SUN));
			
		}
		
		public void initMoonSquares(){
			//TODO refacto enum ? set ?
			this.put(new Position(5,5), new Square(SquareType.MOON));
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

		public String toAscii() {
			//TODO fix
			int i;
			int j;
			String squareToAscii = Constants.DIVIDER_GAMEBOARD + "\n";
			for (i=1; i < Constants.NB_ROWS_GAMEBOARD+1;i++) {
				for (j=1; j < Constants.NB_COLS_GAMEBOARD+1;j++) {
					Position positionSearched = new Position(i,j);
					if (board.containsKey(positionSearched)) {
						System.out.println(board.get(positionSearched));
						squareToAscii = squareToAscii + "| " + board.get(positionSearched).ascii() + " ";
					} else {
						squareToAscii = squareToAscii + "|   ";
					}
				}
				squareToAscii = squareToAscii + "|\n";
				squareToAscii = squareToAscii + Constants.DIVIDER_GAMEBOARD +  "\n";
			}
			return squareToAscii;
		}
}


