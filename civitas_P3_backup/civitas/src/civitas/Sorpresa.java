package civitas;

import java.util.ArrayList;

public class Sorpresa {
    private String texto;
    private int valor;
    private TipoSorpresa tipo;
    private MazoSorpresas mazo;
    private Tablero tablero;

    public Sorpresa(TipoSorpresa tipo, Tablero tablero) {
        this.tipo = tipo;
        this.tablero = tablero;
        init();
    }

    public Sorpresa(TipoSorpresa tipo, Tablero tablero, int valor, String texto) {
        this.tipo = tipo;
        this.tablero = tablero;
        this.valor = valor;
        this.texto = texto;
        init();
    }

    public Sorpresa(TipoSorpresa tipo, int valor, String texto) {
        this.tipo = tipo;
        this.valor = valor;
        this.texto = texto;
        init();
    }

    public Sorpresa(TipoSorpresa tipo, MazoSorpresas mazo) {
        this.tipo = tipo;
        this.mazo = mazo;
        init();
    }

    private void init() {
        if (texto == null) {
            texto = "";
        }
        if (valor == 0) {
            valor = -1;
        }
    }

    public boolean jugadorCorrecto(int actual, ArrayList<Jugador> todos) {
        return actual >= 0 && actual < todos.size();
    }

    public void informe(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            Diario.getInstance().ocurreEvento("Aplicando sorpresa " + texto +
                    " al jugador " + todos.get(actual).getNombre());
        }
    }

    public void aplicarAJugador(int actual, ArrayList<Jugador> todos) {
        switch (tipo) {
            case IRCARCEL:
                aplicarAJugador_irCarcel(actual, todos);
                break;
            case IRCASILLA:
                aplicarAJugador_irACasilla(actual, todos);
                break;
            case PAGARCOBRAR:
                aplicarAJugador_pagarCobrar(actual, todos);
                break;
            case PORCASAHOTEL:
                aplicarAJugador_porCasaHotel(actual, todos);
                break;
            case PORJUGADOR:
                aplicarAJugador_porJugador(actual, todos);
                break;
            case SALIRCARCEL:
                aplicarAJugador_salirCarcel(actual, todos);
                break;
        }
    }

    public void aplicarAJugador_irCarcel(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            todos.get(actual).encarcelar(tablero.getCarcel());
        }
    }

    public void aplicarAJugador_irACasilla(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            int casillaActual = todos.get(actual).getNumCasillaActual();
            int tirada = tablero.calcularTirada(casillaActual, valor);
            int nuevaPos = tablero.nuevaPosicion(casillaActual, tirada);
            todos.get(actual).moverACasilla(nuevaPos);
            tablero.getCasilla(nuevaPos).recibeJugador(actual, todos);
        }
    }

    public void aplicarAJugador_pagarCobrar(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            todos.get(actual).modificarSaldo(valor);
        }
    }

    public void aplicarAJugador_porCasaHotel(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            int cantidad = todos.get(actual).cantidadCasasHoteles();
            todos.get(actual).modificarSaldo(valor * cantidad);
        }
    }

    public void aplicarAJugador_porJugador(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            Sorpresa pagar = new Sorpresa(TipoSorpresa.PAGARCOBRAR, -valor, "Pagar a jugador");
            Sorpresa cobrar = new Sorpresa(TipoSorpresa.PAGARCOBRAR, valor * (todos.size() - 1), "Cobrar de jugadores");

            for (int i = 0; i < todos.size(); i++) {
                if (i != actual) {
                    pagar.aplicarAJugador(i, todos);
                }
            }
            cobrar.aplicarAJugador(actual, todos);
        }
    }

    public void aplicarAJugador_salirCarcel(int actual, ArrayList<Jugador> todos) {
        if (jugadorCorrecto(actual, todos)) {
            informe(actual, todos);
            boolean alguienTieneSalvoconducto = false;
            for (Jugador jugador : todos) {
                if (jugador.tieneSalvoconducto()) {
                    alguienTieneSalvoconducto = true;
                    break;
                }
            }
            if (!alguienTieneSalvoconducto) {
                todos.get(actual).obtenerSalvoconducto(this);
                salirDelMazo();
            }
        }
    }

    public void salirDelMazo() {
        if (tipo == TipoSorpresa.SALIRCARCEL) {
            mazo.inhabilitarCartaEspecial(this);
        }
    }

    public void usada() {
        if (tipo == TipoSorpresa.SALIRCARCEL) {
            mazo.habilitarCartaEspecial(this);
        }
    }

    public String toString() {
        return texto.isEmpty() ? tipo.toString() : texto;
    }
}