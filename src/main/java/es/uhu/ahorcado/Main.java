package es.uhu.ahorcado;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		try (Scanner sc = new Scanner(System.in)) {
			Diccionario diccionario = new Diccionario();
			Partida partida = new Partida(diccionario.palabraAleatoria());

			System.out.println("=== JUEGO DEL AHORCADO ===");
			System.out.println();

			while (partida.getProgreso().contains("_")) {
				System.out.println("Palabra: " + partida.getProgreso());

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

				boolean acierto = partida.probarLetra(entrada.charAt(0));
				if (!acierto) {
					System.out.println("La letra no está en la palabra.");
				}
				System.out.println();
			}

			System.out.println("Palabra: " + partida.getProgreso());
			sc.close();
		}
	}
}
