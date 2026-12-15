package es.uhu.ahorcado;

public class Main {

    public static void main(String[] args) {
        Diccionario diccionario = new Diccionario();
        Partida partida = new Partida(diccionario.palabraAleatoria());

        System.out.println("=== JUEGO DEL AHORCADO ===");
        System.out.println();
        System.out.println("Palabra: " + partida.getProgreso());
        System.out.println("Fallos: " + partida.getFallos() + "/" + Partida.MAX_FALLOS);
    }

}