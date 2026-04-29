package juegoTexto;

import civitas.CivitasJuego;
import civitas.Dado;
import java.util.ArrayList;

public class TestP3 {
    public static void main(String[] args) {
        VistaTextual vista = new VistaTextual();

        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Juan");
        nombres.add("Maria");
        nombres.add("Pepe");
        nombres.add("Rosa");

        CivitasJuego juego = new CivitasJuego(nombres);

        Dado.getInstance().setDebug(true); // Forced debug mode for predictable testing

        Controlador controlador = new Controlador(juego, vista);

        controlador.juega();
    }
}