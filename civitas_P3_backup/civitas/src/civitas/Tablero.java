package civitas;

import java.util.ArrayList;

public class Tablero {
    private int numCasillaCarcel;
    private ArrayList<Casilla> casillas;
    private int porSalida;
    private boolean tieneJuez;

    public Tablero(int numCasillaCarcel) {
        if (numCasillaCarcel >= 1) {
            this.numCasillaCarcel = numCasillaCarcel;
        } else {
            this.numCasillaCarcel = 1;
        }
        casillas = new ArrayList<>();
        porSalida = 0;
        tieneJuez = false;
    }

    private boolean correcto() {
        return !casillas.isEmpty() && tieneJuez;
    }

    private boolean correcto(int numCasilla) {
        return correcto() && numCasilla >= 0 && numCasilla < casillas.size();
    }

    public int getCarcel() {
        return numCasillaCarcel;
    }

    public int getPorSalida() {
        int resultado = porSalida;
        if (porSalida > 0) {
            porSalida--;
        }
        return resultado;
    }

    public void añadeCasilla(Casilla casilla) {
        if (casillas.isEmpty()) {
            casillas.add(casilla);
        } else {
            casillas.add(casilla);
        }
    }

    public void añadeJuez() {
        if (!tieneJuez) {
            Casilla juez = new Casilla(numCasillaCarcel, "Juez");
            casillas.add(juez);
            tieneJuez = true;
        }
    }

    public Casilla getCasilla(int numCasilla) {
        if (correcto(numCasilla)) {
            return casillas.get(numCasilla);
        }
        return null;
    }

    public int nuevaPosicion(int actual, int tirada) {
        if (!correcto()) {
            return -1;
        }
        int nueva = (actual + tirada) % casillas.size();
        if (nueva != actual + tirada) {
            porSalida++;
        }
        return nueva;
    }

    public int calcularTirada(int origen, int destino) {
        int tirada = destino - origen;
        if (tirada < 0) {
            tirada += casillas.size();
        }
        return tirada;
    }

    public ArrayList<Casilla> getCasillas() {
        return new ArrayList<>(casillas);
    }
}