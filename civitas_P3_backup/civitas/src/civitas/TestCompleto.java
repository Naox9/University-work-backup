package civitas;

import java.util.ArrayList;
import java.util.Arrays;

public class TestCompleto {
    public static void main(String[] args) {
        System.out.println("=== Test Completo Civitas ===");

        ArrayList<String> nombres = new ArrayList<>(Arrays.asList("Naoufal", "Mohamed", "Maria"));
        CivitasJuego juego = new CivitasJuego(nombres);

        System.out.println("Jugadores creados: " + juego.getJugadores().size());
        System.out.println("Jugador actual: " + juego.getJugadorActual().getNombre());

        System.out.println("Info jugador actual: " + juego.infoJugadorTexto());

        System.out.println("Casilla actual: " + juego.getCasillaActual().getNombre());

        System.out.println("=== Test Completo finalizado ===");

        while (Diario.getInstance().eventosPendientes()) {
            System.out.println("Diario: " + Diario.getInstance().leerEvento());
        }
    }
}