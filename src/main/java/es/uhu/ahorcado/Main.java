package es.uhu.ahorcado;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            Diccionario diccionario = new Diccionario();
            Partida partida = new Partida(diccionario.palabraAleatoria());

            System.out.println("=== JUEGO DEL AHORCADO ===");
            System.out.println();

            while (!partida.haGanado() && !partida.haPerdido()) {
                System.out.println(Dibujo.paraFallos(partida.getFallos()));
                System.out.println("Palabra: " + partida.getProgreso());
                System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);

                String entrada = "";
                while (entrada.isEmpty()) {
                    System.out.print("Introduce una letra: ");
                    if (!sc.hasNextLine()) {
                        return;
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
        }
    }
}