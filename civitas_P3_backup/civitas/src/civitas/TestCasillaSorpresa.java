package civitas;

import java.util.ArrayList;

public class TestCasillaSorpresa {
    public static void main(String[] args) {
        System.out.println("=== Test Casilla y Sorpresa ===");

        ArrayList<Jugador> jugadores = new ArrayList<>();
        jugadores.add(new Jugador("Carlos"));
        jugadores.add(new Jugador("Elena"));

        Tablero tablero = new Tablero(5);
        MazoSorpresas mazo = new MazoSorpresas();

        Casilla descanso = new Casilla("Descanso");
        Casilla impuesto = new Casilla(200, "Impuesto");
        Casilla carcel = new Casilla(5, "Cárcel");
        Casilla sorpresa = new Casilla(mazo, "Sorpresa");

        System.out.println("Casilla descanso: " + descanso.toString());
        System.out.println("Casilla impuesto: " + impuesto.toString());
        System.out.println("Casilla cárcel: " + carcel.toString());
        System.out.println("Casilla sorpresa: " + sorpresa.toString());

        System.out.println("=== Test Casilla y Sorpresa completado ===");

        while (Diario.getInstance().eventosPendientes()) {
            System.out.println("Diario: " + Diario.getInstance().leerEvento());
        }
    }
}