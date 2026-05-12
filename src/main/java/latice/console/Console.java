package latice.console;

public class Console {

	private Console() {}
	public static final String HORIZONTAL_LINE = "--------------------------------------------";
	
	public static void message(String text) {		
		 System.out.println("\n" + "TESTING METHOD : " + text + "\n");
	}

	public static void title(String text) {
		System.out.println("");
		System.out.println(HORIZONTAL_LINE);
		System.out.println(text);
		System.out.println(HORIZONTAL_LINE);
		System.out.println("");
	}

}