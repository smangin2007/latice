package latice.application;

import latice.model.GameBoard;
import latice.model.Rack;

public interface GameView {
	public void showGameBoard(GameBoard gameBoard);
	public void showRack(Rack rack);
}
