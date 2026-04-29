package civitas;

public class TituloPropiedad {
    private float alquilerBase;
    private static final float factorInteresesHipoteca = 1.1f;
    private float factorRevalorizacion;
    private float hipotecaBase;
    private boolean hipotecado;
    private String nombre;
    private int numCasas;
    private int numHoteles;
    private float precioCompra;
    private float precioEdificar;
    private Jugador propietario;

    public TituloPropiedad(String nom, float ab, float fr, float hb, float pc, float pe) {
        nombre = nom;
        alquilerBase = ab;
        factorRevalorizacion = fr;
        hipotecaBase = hb;
        precioCompra = pc;
        precioEdificar = pe;
        hipotecado = false;
        numCasas = 0;
        numHoteles = 0;
        propietario = null;
    }

    void actualizaPropietarioPorConversion(Jugador jugador) {
        propietario = jugador;
    }

    public boolean cancelarHipoteca(Jugador jugador) {
        boolean result = false;
        if (hipotecado && esEsteElPropietario(jugador)) {
            float cantidad = getImporteCancelarHipoteca();
            if (jugador.paga(cantidad)) {
                hipotecado = false;
                result = true;
            }
        }
        return result;
    }

    public int cantidadCasasHoteles() {
        return numCasas + numHoteles;
    }

    public boolean comprar(Jugador jugador) {
        boolean result = false;
        if (!tienePropietario()) {
            propietario = jugador;
            result = true;
            jugador.paga(precioCompra);
        }
        return result;
    }

    public boolean construirCasa(Jugador jugador) {
        boolean result = false;
        if (esEsteElPropietario(jugador)) {
            jugador.paga(precioEdificar);
            numCasas++;
            result = true;
        }
        return result;
    }

    public boolean construirHotel(Jugador jugador) {
        boolean result = false;
        if (esEsteElPropietario(jugador)) {
            jugador.paga(precioEdificar);
            numHoteles++;
            result = true;
        }
        return result;
    }

    public boolean derruirCasas(int n, Jugador jugador) {
        if (esEsteElPropietario(jugador) && numCasas >= n) {
            numCasas -= n;
            return true;
        }
        return false;
    }

    public boolean esEsteElPropietario(Jugador jugador) {
        return propietario == jugador;
    }

    public boolean getHipotecado() {
        return hipotecado;
    }

    public float getImporteCancelarHipoteca() {
        return getImporteHipoteca() * factorInteresesHipoteca;
    }

    public float getImporteHipoteca() {
        return hipotecaBase * (1 + (numCasas * 0.5f) + (numHoteles * 2.5f));
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumCasas() {
        return numCasas;
    }

    public int getNumHoteles() {
        return numHoteles;
    }

    public float getPrecioAlquiler() {
        if (hipotecado || propietarioEncarcelado()) {
            return 0;
        }
        return alquilerBase * (1 + (numCasas * 0.5f) + (numHoteles * 2.5f));
    }

    public float getPrecioCompra() {
        return precioCompra;
    }

    public float getPrecioEdificar() {
        return precioEdificar;
    }

    public float getPrecioVenta() {
        return precioCompra + (precioEdificar * (numCasas + numHoteles)) * factorRevalorizacion;
    }

    public Jugador getPropietario() {
        return propietario;
    }

    public boolean hipotecar(Jugador jugador) {
        if (!hipotecado && esEsteElPropietario(jugador)) {
            jugador.recibe(getImporteHipoteca());
            hipotecado = true;
            return true;
        }
        return false;
    }

    public boolean propietarioEncarcelado() {
        return propietario != null && propietario.isEncarcelado();
    }

    public boolean tienePropietario() {
        return propietario != null;
    }

    public String toString() {
        return nombre + " (Precio: " + precioCompra + ", Casas: " + numCasas + ", Hoteles: " + numHoteles + ")";
    }

    public void tramitarAlquiler(Jugador jugador) {
        if (tienePropietario() && !esEsteElPropietario(jugador)) {
            float precioAlquiler = getPrecioAlquiler();
            jugador.pagaAlquiler(precioAlquiler);
            propietario.recibe(precioAlquiler);
        }
    }

    public boolean vender(Jugador jugador) {
        if (esEsteElPropietario(jugador) && !hipotecado) {
            jugador.recibe(getPrecioVenta());
            propietario = null;
            numCasas = 0;
            numHoteles = 0;
            return true;
        }
        return false;
    }
}