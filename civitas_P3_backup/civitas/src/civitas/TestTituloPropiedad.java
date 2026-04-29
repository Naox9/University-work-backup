package civitas;

public class TestTituloPropiedad {
    public static void main(String[] args) {
        System.out.println("=== Test TituloPropiedad ===");

        Jugador jugador = new Jugador("Maria");
        TituloPropiedad propiedad = new TituloPropiedad("Calle Mayor", 50, 1.2f, 200, 1000, 500);

        System.out.println("Propiedad: " + propiedad.toString());
        System.out.println("Tiene propietario: " + propiedad.tienePropietario());

        boolean comprado = propiedad.comprar(jugador);
        System.out.println("Comprado: " + comprado);
        System.out.println("Tiene propietario después: " + propiedad.tienePropietario());
        System.out.println("Saldo jugador después compra: " + jugador.getSaldo());

        System.out.println("Precio alquiler: " + propiedad.getPrecioAlquiler());

        boolean casaConstruida = propiedad.construirCasa(jugador);
        System.out.println("Casa construida: " + casaConstruida);
        System.out.println("Número de casas: " + propiedad.getNumCasas());
        System.out.println("Saldo después construir casa: " + jugador.getSaldo());

        System.out.println("=== Test TituloPropiedad completado ===");

        while (Diario.getInstance().eventosPendientes()) {
            System.out.println("Diario: " + Diario.getInstance().leerEvento());
        }
    }
}