package es.uhu.ahorcado;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Partida {

    public static final int MAX_FALLOS = 6;

    private final String palabra;
    private final char[] progreso;
    private int fallos;
    private final Set<Character> letrasUsadas = new HashSet<>();

    public Partida(String palabra) {
        this.palabra = palabra.toUpperCase();
        this.progreso = new char[this.palabra.length()];
        Arrays.fill(progreso, '_');
        this.fallos = 0;
    }

    public boolean yaUsada(char letra) {
        return letrasUsadas.contains(Character.toUpperCase(letra));
    }

    public boolean probarLetra(char letra) {
        letra = Character.toUpperCase(letra);
        if (letrasUsadas.contains(letra)) {
            return false;
        }
        letrasUsadas.add(letra);
        boolean acierto = false;

        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letra) {
                progreso[i] = letra;
                acierto = true;
            }
        }

        if (!acierto) {
            fallos++;
        }
        return acierto;
    }

    public boolean haGanado() {
        for (char c : progreso) {
            if (c == '_') {
                return false;
            }
        }
        return true;
    }

    public boolean haPerdido() {
        return fallos >= MAX_FALLOS;
    }

    public String getProgreso() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < progreso.length; i++) {
            if (i > 0) {
                sb.append(' ');
            }
            sb.append(progreso[i]);
        }
        return sb.toString();
    }

    public int getFallos() {
        return fallos;
    }

    public String getPalabra() {
        return palabra;
    }
}