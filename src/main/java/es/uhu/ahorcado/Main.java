package es.uhu.ahorcado;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			Diccionario diccionario = new Diccionario();
			Partida partida = new Partida(diccionario.palabraAleatoria());

			System.out.println("=== JUEGO DEL AHORCADO ===");
			System.out.println();

			while (partida.getProgreso().contains("_") && partida.getFallos() < Partida.MAX_FALLOS) {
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

				partida.probarLetra(entrada.charAt(0));
				System.out.println();
			}

			System.out.println(Dibujo.paraFallos(partida.getFallos()));
			System.out.println("Palabra: " + partida.getProgreso());
			System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
		}
	}
}
