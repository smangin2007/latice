package latice.model;

public class Tile {
	private final TileShape shape;
	private final TileColor color;
	
	public Tile(TileShape shape, TileColor color) {
		super();
		this.shape = shape;
		this.color = color;
	}
	public TileShape getShape() {
		return shape;
	}
	
	public TileColor getColor() {
		return color;
	}
	
	public boolean matches(Tile other) {
		return (other.getShape() == this.shape) || (other.getColor() == this.color);
	}
	
	@Override
	public String toString() {
		return "Tile [shape=" + shape + ", color=" + color + "]";
	}
	
	
}
