package civitas;

public class TestJugador {
    public static void main(String[] args) {
        System.out.println("=== Test Jugador ===");

        Jugador jugador1 = new Jugador("Ana");
        Jugador jugador2 = new Jugador("Luis");

        System.out.println("Jugador 1: " + jugador1.toString());
        System.out.println("Jugador 2: " + jugador2.toString());

        jugador1.modificarSaldo(500);
        System.out.println("Ana recibe 500: " + jugador1.getSaldo());

        jugador1.paga(200);
        System.out.println("Ana paga 200: " + jugador1.getSaldo());

        System.out.println("Ana puede gastar 1000: " + jugador1.puedoGastar(1000));
        System.out.println("Ana puede gastar 100: " + jugador1.puedoGastar(100));

        System.out.println("Ana encarcelada: " + jugador1.isEncarcelado());
        jugador1.encarcelar(10);
        System.out.println("Ana encarcelada después: " + jugador1.isEncarcelado());

        System.out.println("Comparación saldo: " + jugador1.compareTo(jugador2));

        System.out.println("=== Test Jugador completado ===");

        while (Diario.getInstance().eventosPendientes()) {
            System.out.println("Diario: " + Diario.getInstance().leerEvento());
        }
    }
}