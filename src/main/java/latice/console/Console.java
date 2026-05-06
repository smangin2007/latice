package latice.console;

public class Console {

	public static final String HORIZONTAL_LINE = "--------------------------------------------";

	public static String message(String text) {		
		return "TESTING METHOD : " + text + "\n";
	}

	public static void title(String text) {
		System.out.println("\n");
		System.out.println(HORIZONTAL_LINE);
		System.out.println(text);
		System.out.println(HORIZONTAL_LINE);
		System.out.println("\n");
	}

	public static final String DIVIDER_GAMEBOARD = "-------------------------------------------";

}