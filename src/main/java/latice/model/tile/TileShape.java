package latice.model.tile;

public enum TileShape {
	FEATHER("\uD83E\uDEB6"),
	BIRD("\uD83D\uDC26"),
	TURTLE("\uD83D\uDC22"),
	FLOWER("\uD83C\uDF38"),
	GECKO("\uD83E\uDD8E"),
	DOLPHIN("\uD83D\uDC2C");
	
	private final String ascii;

	TileShape(String ascii) {
		this.ascii = ascii;
	}

	public final String ascii() {
		return this.ascii;
	}
}
