package juegoTexto;

import civitas.CivitasJuego;
import civitas.GestionesInmobiliarias;
import civitas.OperacionInmobiliaria;
import civitas.OperacionesJuego;
import civitas.Respuestas;
import civitas.SalidasCarcel;

import java.util.ArrayList;

public class Controlador {
    private CivitasJuego juego;
    private VistaTextual vista;

    public Controlador(CivitasJuego juego, VistaTextual vista) {
        this.juego = juego;
        this.vista = vista;
    }

    public void juega() {
        vista.setCivitasJuego(juego);

        while (!juego.finalDelJuego()) {
            vista.actualizarVista();
            vista.pausa();

            OperacionesJuego operacion = juego.siguientePaso();
            vista.mostrarSiguienteOperacion(operacion);

            if (operacion != OperacionesJuego.PASAR_TURNO) {
                vista.mostrarEventos();
            }

            if (!juego.finalDelJuego()) {
                switch (operacion) {
                    case COMPRAR:
                        Respuestas respuesta = vista.comprar();
                        if (respuesta == Respuestas.SI) {
                            juego.comprar();
                        }
                        juego.siguientePasoCompletado(operacion);
                        break;

                    case GESTIONAR:
                        vista.gestionar();
                        int iGestion = vista.getGestion();
                        int iPropiedad = vista.getPropiedad();

                        GestionesInmobiliarias gestion = GestionesInmobiliarias.values()[iGestion];
                        OperacionInmobiliaria opInmob = new OperacionInmobiliaria(gestion, iPropiedad);

                        // Si la gestión es TERMINAR, completamos paso. Si no, ejecutamos y el bucle sigue (vuelve a GESTIONAR)
                        if (opInmob.getGestion() == GestionesInmobiliarias.TERMINAR) {
                            juego.siguientePasoCompletado(operacion);
                        } else {
                            if (iPropiedad != -1) {
                                switch (opInmob.getGestion()) {
                                    case VENDER:
                                        juego.vender(iPropiedad);
                                        break;
                                    case HIPOTECAR:
                                        juego.hipotecar(iPropiedad);
                                        break;
                                    case CANCELAR_HIPOTECA:
                                        juego.cancelarHipoteca(iPropiedad);
                                        break;
                                    case CONSTRUIR_CASA:
                                        juego.construirCasa(iPropiedad);
                                        break;
                                    case CONSTRUIR_HOTEL:
                                        juego.construirHotel(iPropiedad);
                                        break;
                                }
                            }
                        }
                        break;

                    case SALIR_CARCEL:
                        SalidasCarcel salida = vista.salirCarcel();
                        if (salida == SalidasCarcel.PAGANDO) {
                            juego.salirCarcelPagando();
                        } else {
                            juego.salirCarcelTirando();
                        }
                        juego.siguientePasoCompletado(operacion);
                        break;
                }
            }
        }

        System.out.println("======= JUEGO TERMINADO =======");
        System.out.println("Ranking: " + juego.ranking());
    }
}
