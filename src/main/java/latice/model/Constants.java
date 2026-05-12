package latice.model;

import java.util.Set;

public class Constants {
	
	public static final int NB_ROWS_GAMEBOARD = 9;
	public static final int	NB_COLS_GAMEBOARD = 9;
	public static final int NB_TILES_TILEBAG = 84;
	public static final int NB_MAX_TILES_RACK = 5;
	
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
	
	public static final Set<Position> MOON_POSITIONS = Set.of(
			new Position(5,5)
	); 
}
