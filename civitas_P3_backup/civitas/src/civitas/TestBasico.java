package civitas;

public class TestBasico {
    public static void main(String[] args) {
        System.out.println("=== Test Básico Civitas ===");

        Diario diario = Diario.getInstance();
        diario.ocurreEvento("Juego iniciado");
        System.out.println("Eventos pendientes: " + diario.eventosPendientes());

        Dado dado = Dado.getInstance();
        dado.setDebug(true);
        System.out.println("Dado en modo debug: ON");

        System.out.println("Estado inicial: " + EstadosJuego.INICIO_TURNO);
        System.out.println("Operación: " + OperacionesJuego.AVANZAR);

        System.out.println("=== Test completado ===");
    }
}
