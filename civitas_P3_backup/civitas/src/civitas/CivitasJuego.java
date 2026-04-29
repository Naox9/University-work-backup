package civitas;

import java.util.ArrayList;
import java.util.Collections;

public class CivitasJuego {
    private int indiceJugadorActual;
    private ArrayList<Jugador> jugadores;
    private MazoSorpresas mazo;
    private Tablero tablero;
    private EstadosJuego estado;
    private GestorEstados gestorEstados;

    public CivitasJuego(ArrayList<String> nombres) {
        jugadores = new ArrayList<>();
        for (String nombre : nombres) {
            jugadores.add(new Jugador(nombre));
        }

        gestorEstados = new GestorEstados();
        estado = gestorEstados.estadoInicial();

        Dado dado = Dado.getInstance();
        indiceJugadorActual = dado.quienEmpieza(jugadores.size());

        mazo = new MazoSorpresas();
        tablero = new Tablero(5); // Size should be larger in final version, but 5 is fine for testing

        inicializarTablero(mazo);
        inicializarMazoSorpresas(tablero);
    }

    public void inicializarTablero(MazoSorpresas mazo) {
        tablero.añadeCasilla(new Casilla("Salida"));
        tablero.añadeCasilla(new Casilla(new TituloPropiedad("Calle 1", 50, 1.1f, 150, 300, 100)));
        tablero.añadeCasilla(new Casilla(new TituloPropiedad("Calle 2", 50, 1.1f, 150, 300, 100)));
        tablero.añadeCasilla(new Casilla(mazo, "Sorpresa"));
        tablero.añadeCasilla(new Casilla(new TituloPropiedad("Calle 3", 50, 1.1f, 150, 300, 100)));
        tablero.añadeJuez();
    }

    public void inicializarMazoSorpresas(Tablero tablero) {
        mazo.alMazo(new Sorpresa(TipoSorpresa.PAGARCOBRAR, 100, "Cobras 100"));
        mazo.alMazo(new Sorpresa(TipoSorpresa.PAGARCOBRAR, -100, "Pagas 100"));
        mazo.alMazo(new Sorpresa(TipoSorpresa.IRCARCEL, tablero));
        mazo.alMazo(new Sorpresa(TipoSorpresa.IRCASILLA, tablero, 3, "Ve a la casilla 3"));
        mazo.alMazo(new Sorpresa(TipoSorpresa.SALIRCARCEL, mazo));
    }

    public void avanzaJugador() {
        Jugador jugadorActual = getJugadorActual();
        int posicionActual = jugadorActual.getNumCasillaActual();
        int tirada = Dado.getInstance().tirar();
        int posicionNueva = tablero.nuevaPosicion(posicionActual, tirada);
        Casilla casilla = tablero.getCasilla(posicionNueva);

        contabilizarPasosPorSalida(jugadorActual); // 1. Check before moving
        jugadorActual.moverACasilla(posicionNueva);
        casilla.recibeJugador(indiceJugadorActual, jugadores);
        contabilizarPasosPorSalida(jugadorActual); // 2. Check after moving (P3 requirement)
    }

    public OperacionesJuego siguientePaso() {
        Jugador jugadorActual = getJugadorActual();
        OperacionesJuego operacion = gestorEstados.operacionesPermitidas(jugadorActual, estado);

        if (operacion == OperacionesJuego.PASAR_TURNO) {
            pasarTurno();
            siguientePasoCompletado(operacion);
        } else if (operacion == OperacionesJuego.AVANZAR) {
            avanzaJugador();
            siguientePasoCompletado(operacion);
        }
        return operacion;
    }

    public void siguientePasoCompletado(OperacionesJuego operacion) {
        estado = gestorEstados.siguienteEstado(getJugadorActual(), estado, operacion);
    }

    public boolean comprar() {
        Jugador jugadorActual = getJugadorActual();
        int numCasillaActual = jugadorActual.getNumCasillaActual();
        Casilla casilla = tablero.getCasilla(numCasillaActual);
        TituloPropiedad titulo = casilla.getTituloPropiedad();
        return jugadorActual.comprar(titulo);
    }

    // --- Delegate Methods ---

    public boolean construirCasa(int ip) {
        return getJugadorActual().construirCasa(ip);
    }

    public boolean construirHotel(int ip) {
        return getJugadorActual().construirHotel(ip);
    }

    public boolean hipotecar(int ip) {
        return getJugadorActual().hipotecar(ip);
    }

    public boolean cancelarHipoteca(int ip) {
        return getJugadorActual().cancelarHipoteca(ip);
    }

    public boolean vender(int ip) {
        return getJugadorActual().vender(ip);
    }

    public boolean salirCarcelPagando() {
        return getJugadorActual().salirCarcelPagando();
    }

    public boolean salirCarcelTirando() {
        return getJugadorActual().salirCarcelTirando();
    }

    public void pasarTurno() {
        indiceJugadorActual = (indiceJugadorActual + 1) % jugadores.size();
    }

    public void contabilizarPasosPorSalida(Jugador jugadorActual) {
        while (tablero.getPorSalida() > 0) {
            jugadorActual.pasaPorSalida();
        }
    }

    public boolean finalDelJuego() {
        for (Jugador jugador : jugadores) {
            if (jugador.enBancarrota()) {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Jugador> ranking() {
        ArrayList<Jugador> ranking = new ArrayList<>(jugadores);
        Collections.sort(ranking, Collections.reverseOrder());
        return ranking;
    }

    public Jugador getJugadorActual() {
        return jugadores.get(indiceJugadorActual);
    }

    public Casilla getCasillaActual() {
        return tablero.getCasilla(getJugadorActual().getNumCasillaActual());
    }

    public String infoJugadorTexto() {
        return getJugadorActual().toString();
    }


    public ArrayList<Jugador> getJugadores() {
        return jugadores;
    }
}