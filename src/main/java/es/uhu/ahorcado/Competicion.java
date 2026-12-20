package es.uhu.ahorcado;

public class Competicion {

    public static final int VICTORIAS_PARA_GANAR = 3;

    private final String[] nombres;
    private final int[] victorias = new int[2];
    private int numeroPartida = 1;

    public Competicion(String jugador1, String jugador2) {
        this.nombres = new String[] {jugador1, jugador2};
    }

    private int indicePropone() {
        return (numeroPartida - 1) % 2;
    }

    private int indiceAdivina() {
        return 1 - indicePropone();
    }

    public String quienPropone() {
        return nombres[indicePropone()];
    }

    public String quienAdivina() {
        return nombres[indiceAdivina()];
    }

    public void registrarResultado(boolean haAdivinado) {
        if (haAdivinado) {
            victorias[indiceAdivina()]++;
        } else {
            victorias[indicePropone()]++;
        }
        numeroPartida++;
    }

    public boolean hayGanador() {
        return victorias[0] >= VICTORIAS_PARA_GANAR || victorias[1] >= VICTORIAS_PARA_GANAR;
    }

    public String getGanador() {
        if (victorias[0] >= VICTORIAS_PARA_GANAR) {
            return nombres[0];
        }
        if (victorias[1] >= VICTORIAS_PARA_GANAR) {
            return nombres[1];
        }
        return null;
    }

    public int getNumeroPartida() {
        return numeroPartida;
    }

    public String getMarcador() {
        return nombres[0] + " " + victorias[0] + " - " + victorias[1] + " " + nombres[1];
    }
}