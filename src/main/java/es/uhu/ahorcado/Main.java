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

            if (opcion.equals("1")) {
                jugarPartida(new Partida(new Diccionario().palabraAleatoria()), sc);
            } else {
                jugarCompeticion(sc);
            }
        }
    }

    public static void jugarCompeticion(Scanner sc) {
        String jugador1 = leerNombre(sc, "Nombre del jugador 1: ");
        if (jugador1 == null) {
            return;
        }
        String jugador2 = leerNombre(sc, "Nombre del jugador 2: ");
        if (jugador2 == null) {
            return;
        }
        System.out.println();

        Competicion competicion = new Competicion(jugador1, jugador2);
        while (!competicion.hayGanador()) {
            System.out.println("--- Partida " + competicion.getNumeroPartida() + " ---");
            System.out.println(competicion.quienPropone() + " propone y " + competicion.quienAdivina() + " adivina.");
            System.out.println();

            String palabra = leerPalabraOculta(sc, competicion.quienPropone(), competicion.quienAdivina());
            if (palabra == null) {
                return;
            }
            boolean haAdivinado = jugarPartida(new Partida(palabra), sc);
            competicion.registrarResultado(haAdivinado);

            System.out.println();
            System.out.println("Marcador: " + competicion.getMarcador());
            System.out.println();
        }

        System.out.println("¡" + competicion.getGanador() + " gana la competición!");
    }

    public static String leerNombre(Scanner sc, String mensaje) {
        String nombre = "";
        while (nombre.isEmpty()) {
            System.out.print(mensaje);
            if (!sc.hasNextLine()) {
                return null;
            }
            nombre = sc.nextLine().trim();
            if (nombre.isEmpty()) {
                System.out.println("El nombre no puede estar vacío.");
            }
        }
        return nombre;
    }

    public static String leerPalabraOculta(Scanner sc, String propone, String adivina) {
        String palabra = "";
        while (!palabra.matches("[A-Za-zÑñ]+")) {
            System.out.print(propone + ", escribe la palabra secreta: ");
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
        System.out.println(adivina + ", te toca adivinar.");
        System.out.println();
        return palabra;
    }

    public static boolean esLetraValida(String entrada) {
        return entrada.length() == 1 && Character.isLetter(entrada.charAt(0));
    }

    public static boolean jugarPartida(Partida partida, Scanner sc) {
        while (!partida.haGanado() && !partida.haPerdido()) {
            System.out.println(Dibujo.paraFallos(partida.getFallos()));
            System.out.println("Palabra: " + partida.getProgreso());
            System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);

            String entrada = "";
            while (!esLetraValida(entrada)) {
                System.out.print("Introduce una letra: ");
                if (!sc.hasNextLine()) {
                    return false;
                }
                entrada = sc.nextLine().trim();
                if (entrada.isEmpty()) {
                    System.out.println("No has escrito nada. Prueba otra vez.");
                } else if (entrada.length() > 1) {
                    System.out.println("Escribe solo una letra cada vez.");
                } else if (!Character.isLetter(entrada.charAt(0))) {
                    System.out.println("Eso no es una letra. Prueba otra vez.");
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