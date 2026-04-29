package civitas;

import java.util.ArrayList;

public class Casilla {
    private String nombre;
    private float importe;
    private int carcel;
    private TipoCasilla tipo;
    private TituloPropiedad titulo;
    private MazoSorpresas mazo;

    public Casilla(String nombre) {
        this.nombre = nombre;
        this.tipo = TipoCasilla.DESCANSO;
        init();
    }

    public Casilla(TituloPropiedad titulo) {
        this.titulo = titulo;
        this.nombre = titulo.getNombre();
        this.tipo = TipoCasilla.CALLE;
        init();
    }

    public Casilla(float cantidad, String nombre) {
        this.nombre = nombre;
        this.importe = cantidad;
        this.tipo = TipoCasilla.IMPUESTO;
        init();
    }

    public Casilla(int numCasillaCarcel, String nombre) {
        this.nombre = nombre;
        this.carcel = numCasillaCarcel;
        this.tipo = TipoCasilla.JUEZ;
        init();
    }

    public Casilla(MazoSorpresas mazo, String nombre) {
        this.nombre = nombre;
        this.mazo = mazo;
        this.tipo = TipoCasilla.SORPRESA;
        init();
    }

    private void init() {
        if (tipo == null) tipo = TipoCasilla.DESCANSO;
    }

    public String getNombre() {
        return nombre;
    }

    public TituloPropiedad getTituloPropiedad() {
        return titulo;
    }


    public void recibeJugador(int actual, ArrayList<Jugador> todos) {
        switch (tipo) {
            case CALLE:
                recibeJugador_calle(actual, todos);
                break;
            case IMPUESTO:
                recibeJugador_impuesto(actual, todos);
                break;
            case JUEZ:
                recibeJugador_juez(actual, todos);
                break;
            case SORPRESA:
                recibeJugador_sorpresa(actual, todos);
                break;
            default: // DESCANSO
                informe(actual, todos);
                break;
        }
    }


    private void recibeJugador_calle(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            Jugador jugador = todos.get(actual);
            if (!titulo.tienePropietario()) {
                jugador.puedeComprarCasilla();
            } else {
                titulo.tramitarAlquiler(jugador);
            }
        }
    }

    private void recibeJugador_impuesto(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            todos.get(actual).pagaImpuesto(importe);
        }
    }

    private void recibeJugador_juez(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            todos.get(actual).encarcelar(carcel);
        }
    }


    private void recibeJugador_sorpresa(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            Sorpresa sorpresa = mazo.siguiente();
            informe(actual, todos);
            sorpresa.aplicarAJugador(actual, todos);
        }
    }

    public boolean jugadorCorrecto(int actual, ArrayList<Jugador> todos) {
        return actual >= 0 && actual < todos.size();
    }

    public void informe(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            Diario.getInstance().ocurreEvento("El jugador " + todos.get(actual).getNombre() +
                    " ha caído en la casilla " + toString());
        }
    }

    @Override
    public String toString() {
        String info = "Casilla: " + nombre + " (" + tipo + ")";
        if (tipo == TipoCasilla.IMPUESTO) {
            info += " - Importe: " + importe;
        } else if (tipo == TipoCasilla.CALLE && titulo != null) {
            info += " - Propiedad: " + titulo.getNombre();
            if (titulo.tienePropietario()) {
                info += " (Dueño: " + titulo.getPropietario().getNombre() + ")";
            }
        }
        return info;
    }
}