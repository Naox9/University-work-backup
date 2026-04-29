package juegoTexto;

import civitas.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

class VistaTextual {

    CivitasJuego juegoModel;
    int iGestion = -1;
    int iPropiedad = -1;
    private static String separador = "=====================";

    private Scanner in;

    VistaTextual() {
        in = new Scanner(System.in);
    }

    void mostrarEstado(String estado) {
        System.out.println(estado);
    }

    void pausa() {
        System.out.print("Pulsa una tecla para continuar...");
        in.nextLine();
    }

    int leeEntero(int max, String msg1, String msg2) {
        boolean ok;
        String cadena;
        int numero = -1;
        do {
            System.out.print(msg1);
            cadena = in.nextLine();
            try {
                numero = Integer.parseInt(cadena);
                ok = true;
            } catch (NumberFormatException e) {
                System.out.println(msg2);
                ok = false;
            }
            if (ok && (numero < 0 || numero >= max)) {
                System.out.println(msg2);
                ok = false;
            }
        } while (!ok);

        return numero;
    }

    int menu(String titulo, ArrayList<String> lista) {
        String tab = "  ";
        int opcion;
        System.out.println(titulo);
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(tab + i + "-" + lista.get(i));
        }

        opcion = leeEntero(lista.size(),
                "\n" + tab + "Elige una opción: ",
                tab + "Valor erróneo");
        return opcion;
    }

    SalidasCarcel salirCarcel() {
        int opcion = menu("Elige la forma para intentar salir de la cárcel",
                new ArrayList<>(Arrays.asList("Pagando", "Tirando el dado")));
        return SalidasCarcel.values()[opcion];
    }

    Respuestas comprar() {
        int opcion = menu("¿Deseas comprar la calle?",
                new ArrayList<>(Arrays.asList("No", "Sí")));
        return Respuestas.values()[opcion];
    }

    void gestionar() {
        ArrayList<String> opciones = new ArrayList<>();
        for (GestionesInmobiliarias g : GestionesInmobiliarias.values()) {
            opciones.add(g.toString());
        }

        iGestion = menu("Elige la gestión inmobiliaria:", opciones);

        if (iGestion != GestionesInmobiliarias.TERMINAR.ordinal()) {
            Jugador jugador = juegoModel.getJugadorActual();
            ArrayList<TituloPropiedad> propiedades = jugador.getPropiedades();

            if (propiedades.isEmpty()) {
                System.out.println("No tienes propiedades para gestionar.");
                iGestion = GestionesInmobiliarias.TERMINAR.ordinal();
            } else {
                System.out.println("Tus propiedades:");
                for (int i = 0; i < propiedades.size(); i++) {
                    System.out.println(i + ": " + propiedades.get(i).toString());
                }
                iPropiedad = leeEntero(propiedades.size(),
                        "Elige el índice de la propiedad: ",
                        "Índice inválido");
            }
        }
    }

    public int getGestion() {
        return iGestion;
    }

    public int getPropiedad() {
        return iPropiedad;
    }

    void mostrarSiguienteOperacion(OperacionesJuego operacion) {
        System.out.println("Siguiente operación: " + operacion.toString());
    }

    void mostrarEventos() {
        while (Diario.getInstance().eventosPendientes()) {
            System.out.println(Diario.getInstance().leerEvento());
        }
    }

    public void setCivitasJuego(CivitasJuego civitas) {
        juegoModel = civitas;
        actualizarVista();
    }

    void actualizarVista() {
        if (juegoModel != null) {
            System.out.println("\n" + separador);
            System.out.println("JUGADOR ACTUAL: " + juegoModel.getJugadorActual().toString());
            System.out.println("CASILLA ACTUAL: " + juegoModel.getCasillaActual().toString());

            ArrayList<TituloPropiedad> propiedades = juegoModel.getJugadorActual().getPropiedades();
            if (propiedades.isEmpty()) {
                System.out.println("No tienes propiedades.");
            } else {
                System.out.println("TUS PROPIEDADES:");
                for (int i = 0; i < propiedades.size(); i++) {
                    System.out.println(i + ": " + propiedades.get(i).toString());
                }
            }
            System.out.println(separador + "\n");
        }
    }
}
