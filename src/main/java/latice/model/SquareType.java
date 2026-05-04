package latice.model;

public enum SquareType {
	NORMAL("\uD83C\uDF19"), 
	SUN("\u2600\uFE0F"), 
	MOON("");
	
	private final String ascii;

	SquareType(String ascii) {
		this.ascii = ascii;
	}

	public final String ascii() {
		return this.ascii;
	}
}
