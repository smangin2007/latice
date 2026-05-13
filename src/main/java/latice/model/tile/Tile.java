 package latice.model.tile;

public class Tile {
	
	public static final Tile NO = null;
	
	private final TileShape shape;
	private final TileColor color;
	
	public Tile(TileShape shape, TileColor color) {
		this.shape = shape;
		this.color = color;
	}
	
	public Tile(TileColor color,TileShape shape) {
		this.shape = shape;
		this.color = color;
	}
	
	public TileShape getShape() {
		return shape;
	}
	
	public TileColor getColor() {
		return color;
	}
	
	public boolean matcheShape(Tile other) {
		return other.getShape() == this.shape;
	}
	
	public boolean matcheColor(Tile other) {
		return other.getColor() == this.color;
	}
	
	
	public boolean matches(Tile other) {
		return (matcheShape(other) || matcheColor(other));
	}
	
	@Override
	public String toString() {
		return "Tile [shape=" + shape + ", color=" + color + "]";
	}
	
	
}
