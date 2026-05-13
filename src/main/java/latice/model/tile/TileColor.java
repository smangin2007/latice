package latice.model.tile;

public enum TileColor {
	YELLOW("\033[38;2;255;255;0m"),
	NAVY("\033[38;2;0;0;87m"),
	MAGENTA("\033[38;2;255;0;255m"),
	RED("\033[38;2;255;0;0m"),
	GREEN("\033[38;2;0;255;0m"),
	TEAL("\033[38;2;0;87;87m");
	
	private final String ascii;

	TileColor(String ascii) {
		this.ascii = ascii;
	}

	public final String ascii() {
		return this.ascii;
	}
}
