package es.uhu.ahorcado;

import java.util.Random;

public class Diccionario {
	private final String[] palabras = {
			"JAVA", "ECLIPSE", "GITHUB", "PROGRAMA", "VARIABLE",
	        "METODO", "CLASE", "OBJETO", "ARRAY", "BUCLE",
	        "COMPILADOR", "TECLADO", "PANTALLA", "SOFTWARE", "HUELVA"
	};
	private final Random random = new Random();


    public String palabraAleatoria() {
        return palabras[random.nextInt(palabras.length)];
    }

}
