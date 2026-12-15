package es.uhu.ahorcado;

public class Dibujo {
	private static final String[] ESTADOS = {
	        "  +---+\n" +
	        "  |   |\n" +
	        "      |\n" +
	        "      |\n" +
	        "      |\n" +
	        "      |\n" +
	        "=========",

	        "  +---+\n" +
	        "  |   |\n" +
	        "  O   |\n" +
	        "      |\n" +
	        "      |\n" +
	        "      |\n" +
	        "=========",

	        "  +---+\n" +
	        "  |   |\n" +
	        "  O   |\n" +
	        "  |   |\n" +
	        "      |\n" +
	        "      |\n" +
	        "=========",

	        "  +---+\n" +
	        "  |   |\n" +
	        "  O   |\n" +
	        " /|   |\n" +
	        "      |\n" +
	        "      |\n" +
	        "=========",

	        "  +---+\n" +
	        "  |   |\n" +
	        "  O   |\n" +
	        " /|\\  |\n" +
	        "      |\n" +
	        "      |\n" +
	        "=========",

	        "  +---+\n" +
	        "  |   |\n" +
	        "  O   |\n" +
	        " /|\\  |\n" +
	        " /    |\n" +
	        "      |\n" +
	        "=========",

	        "  +---+\n" +
	        "  |   |\n" +
	        "  O   |\n" +
	        " /|\\  |\n" +
	        " / \\  |\n" +
	        "      |\n" +
	        "========="
	    };
	
	public static String paraFallos(int fallos) {
        if (fallos < 0) {
            fallos = 0;
        }
        if (fallos >= ESTADOS.length) {
            fallos = ESTADOS.length - 1;
        }
        return ESTADOS[fallos];
    }

}
