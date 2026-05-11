package latice.model.tile;

public enum TileColor {
	YELLOW("Y"),
	NAVY("N"),
	MAGENTA("M"),
	RED("R"),
	GREEN("G"),
	TEAL("T");
	
	private final String ascii;

	TileColor(String ascii) {
		this.ascii = ascii;
	}

	public final String ascii() {
		return this.ascii;
	}
}
