package latice.model;

public enum SpecialSquare {
	SUN("\u2600"), 
	MOON("\uD83C\uDF19");
	
	private final String ascii;

	SpecialSquare(String ascii) {
		this.ascii = ascii;
	}

	public final String ascii() {
		return this.ascii;
	}
}
