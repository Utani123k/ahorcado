package es.uhu.ahorcado;

import java.util.Scanner;

public class Main {

    private static final int LINEAS_OCULTAR = 50;

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("=== JUEGO DEL AHORCADO ===");
            System.out.println();
            System.out.println("1. Jugar contra el sistema");
            System.out.println("2. Dos jugadores");

            String opcion = "";
            while (!opcion.equals("1") && !opcion.equals("2")) {
                System.out.print("Elige una opción: ");
                if (!sc.hasNextLine()) {
                    return;
                }
                opcion = sc.nextLine().trim();
                if (!opcion.equals("1") && !opcion.equals("2")) {
                    System.out.println("Opción no válida. Escribe 1 o 2.");
                }
            }
            System.out.println();

            String palabra;
            if (opcion.equals("1")) {
                palabra = new Diccionario().palabraAleatoria();
            } else {
                palabra = leerPalabraOculta(sc);
                if (palabra == null) {
                    return;
                }
            }

            jugarPartida(new Partida(palabra), sc);
        }
    }

    public static String leerPalabraOculta(Scanner sc) {
        String palabra = "";
        while (!palabra.matches("[A-Za-zÑñ]+")) {
            System.out.print("Jugador 1, escribe la palabra secreta: ");
            if (!sc.hasNextLine()) {
                return null;
            }
            palabra = sc.nextLine().trim();
            if (!palabra.matches("[A-Za-zÑñ]+")) {
                System.out.println("La palabra solo puede tener letras, sin espacios.");
            }
        }
        for (int i = 0; i < LINEAS_OCULTAR; i++) {
            System.out.println();
        }
        System.out.println("Jugador 2, te toca adivinar.");
        System.out.println();
        return palabra;
    }

    public static boolean jugarPartida(Partida partida, Scanner sc) {
        while (!partida.haGanado() && !partida.haPerdido()) {
            System.out.println(Dibujo.paraFallos(partida.getFallos()));
            System.out.println("Palabra: " + partida.getProgreso());
            System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);

            String entrada = "";
            while (entrada.isEmpty()) {
                System.out.print("Introduce una letra: ");
                if (!sc.hasNextLine()) {
                    return false;
                }
                entrada = sc.nextLine().trim();
                if (entrada.isEmpty()) {
                    System.out.println("No has escrito nada. Prueba otra vez.");
                }
            }

            char letra = entrada.charAt(0);
            if (partida.yaUsada(letra)) {
                System.out.println("Ya has probado la letra " + Character.toUpperCase(letra) + ". No cuenta como fallo.");
            } else {
                partida.probarLetra(letra);
            }
            System.out.println();
        }

        System.out.println(Dibujo.paraFallos(partida.getFallos()));
        if (partida.haGanado()) {
            System.out.println("Palabra: " + partida.getProgreso());
            System.out.println("¡Has ganado! La palabra era " + partida.getPalabra() + ".");
        } else {
            System.out.println("Has perdido. La palabra era " + partida.getPalabra() + ".");
        }
        return partida.haGanado();
    }
}