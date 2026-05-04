package latice.model;

public enum SquareType {
	NORMAL(""), 
	SUN("\u2600\uFE0F"), 
	MOON("\uD83C\uDF19");
	
	private final String ascii;

	SquareType(String ascii) {
		this.ascii = ascii;
	}

	public final String ascii() {
		return this.ascii;
	}
}
