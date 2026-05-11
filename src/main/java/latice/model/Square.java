package latice.model;

import latice.model.tile.Tile;

public class Square {
	private SquareType type;
	private Tile tile;
	
	public Square(SquareType type, Tile tile) {
		this.type = type;
		this.tile = tile;
	}
	
	public Square(SquareType type) {
		this.type = type;
		this.tile = null;
	}
	

	public SquareType getType() {
		return type;
	}
	
	public Tile getTile() {
		return tile;
	}
	
	public void placeTile(Tile tile) {
		this.tile = tile;
	}

	public String ascii() {
		return type.ascii();
		//return tile.getShape().ascii() + tile.getColor().ascii();
	}

	@Override
	public String toString() {
		return "Square [type=" + type + ", tile=" + tile + "]";
	}
	
	
	
}
