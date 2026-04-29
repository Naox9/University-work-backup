package civitas;

import java.util.ArrayList;

public class Jugador implements Comparable<Jugador> {
    protected static final int CasasMax = 4;
    protected static final int HotelesMax = 4;
    protected static final int CasasPorHotel = 4;
    protected static final float PasoPorSalida = 1000;
    protected static final float PrecioLibertad = 200;
    protected static final float SaldoInicial = 7500;

    protected boolean encarcelado;
    private String nombre;
    private int numCasillaActual;
    private boolean puedeComprar;
    private float saldo;
    private ArrayList<TituloPropiedad> propiedades;
    private Sorpresa salvoconducto;

    public Jugador(String nombre) {
        this.nombre = nombre;
        this.encarcelado = false;
        this.numCasillaActual = 0;
        this.puedeComprar = true;
        this.saldo = SaldoInicial;
        this.propiedades = new ArrayList<>();
        this.salvoconducto = null;
    }

    protected Jugador(Jugador otro) {
        this.nombre = otro.nombre;
        this.encarcelado = otro.encarcelado;
        this.numCasillaActual = otro.numCasillaActual;
        this.puedeComprar = otro.puedeComprar;
        this.saldo = otro.saldo;
        this.propiedades = new ArrayList<>(otro.propiedades);
        this.salvoconducto = otro.salvoconducto;
    }

    // --- Métodos Consultores y de Estado ---

    public boolean getPuedeComprar() {
        return puedeComprar;
    }

    public boolean tieneAlgoQueGestionar() {
        return !propiedades.isEmpty();
    }

    public boolean puedeComprarCasilla() {
        if (encarcelado) {
            puedeComprar = false;
        } else {
            puedeComprar = true;
        }
        return puedeComprar;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNumCasillaActual() {
        return numCasillaActual;
    }

    public ArrayList<TituloPropiedad> getPropiedades() {
        return new ArrayList<>(propiedades);
    }

    public float getSaldo() {
        return saldo;
    }

    public boolean isEncarcelado() {
        return encarcelado;
    }

    // --- Gestión de Cárcel y Salvoconducto ---

    public boolean debeSerEncarcelado() {
        if (encarcelado) {
            return false;
        }
        if (!tieneSalvoconducto()) {
            return true;
        } else {
            perderSalvoconducto();
            Diario.getInstance().ocurreEvento("Jugador se libra de la carcel");
            return false;
        }
    }

    public boolean encarcelar(int numCasillaCarcel) {
        if (debeSerEncarcelado()) {
            moverACasilla(numCasillaCarcel);
            encarcelado = true;
            Diario.getInstance().ocurreEvento("Jugador encarcelado");
        }
        return encarcelado;
    }

    public boolean obtenerSalvoconducto(Sorpresa sorpresa) {
        if (encarcelado) {
            return false;
        }
        salvoconducto = sorpresa;
        return true;
    }

    public void perderSalvoconducto() {
        if (salvoconducto != null) {
            salvoconducto.usada();
        }
        salvoconducto = null;
    }

    public boolean tieneSalvoconducto() {
        return salvoconducto != null;
    }

    public boolean puedeSalirCarcelPagando() {
        return saldo >= PrecioLibertad;
    }

    public boolean salirCarcelPagando() {
        if (encarcelado && puedeSalirCarcelPagando()) {
            paga(PrecioLibertad);
            encarcelado = false;
            Diario.getInstance().ocurreEvento("Jugador sale de carcel pagando");
            return true;
        }
        return false;
    }

    public boolean salirCarcelTirando() {
        if (encarcelado) {
            Dado dado = Dado.getInstance();
            if (dado.salgoDeLaCarcel()) {
                encarcelado = false;
                Diario.getInstance().ocurreEvento("Jugador sale de carcel tirando");
                return true;
            }
        }
        return false;
    }

    // --- Movimiento y Economía ---

    public boolean pasaPorSalida() {
        modificarSaldo(PasoPorSalida);
        Diario.getInstance().ocurreEvento("Jugador pasa por salida");
        return true;
    }

    public boolean moverACasilla(int numCasilla) {
        if (encarcelado) {
            return false;
        }
        numCasillaActual = numCasilla;
        puedeComprar = false;
        Diario.getInstance().ocurreEvento("Jugador movido a casilla: " + numCasilla);
        return true;
    }

    public boolean paga(float cantidad) {
        return modificarSaldo(cantidad * -1);
    }

    public boolean pagaImpuesto(float cantidad) {
        if (encarcelado) {
            return false;
        }
        return paga(cantidad);
    }

    public boolean pagaAlquiler(float cantidad) {
        if (encarcelado) {
            return false;
        }
        return paga(cantidad);
    }

    public boolean recibe(float cantidad) {
        if (encarcelado) {
            return false;
        }
        return modificarSaldo(cantidad);
    }

    public boolean modificarSaldo(float cantidad) {
        saldo += cantidad;
        Diario.getInstance().ocurreEvento("Saldo modificado: " + cantidad);
        return true;
    }

    public boolean puedoGastar(float precio) {
        if (encarcelado) {
            return false;
        }
        return saldo >= precio;
    }

    public boolean enBancarrota() {
        return saldo < 0;
    }

    // --- Gestión de Propiedades ---

    public boolean existeLaPropiedad(int ip) {
        return ip >= 0 && ip < propiedades.size();
    }

    public int cantidadCasasHoteles() {
        int total = 0;
        for (TituloPropiedad propiedad : propiedades) {
            total += propiedad.cantidadCasasHoteles();
        }
        return total;
    }

    public boolean comprar(TituloPropiedad titulo) {
        if (encarcelado) return false;

        boolean result = false;
        if (puedeComprar) {
            float precio = titulo.getPrecioCompra();
            if (puedoGastar(precio)) {
                result = titulo.comprar(this);
                if (result) {
                    propiedades.add(titulo);
                    Diario.getInstance().ocurreEvento("Jugador " + nombre + " compra propiedad " + titulo.getNombre());
                    puedeComprar = false;
                }
            }
        }
        return result;
    }

    public boolean vender(int ip) {
        if (encarcelado) {
            return false;
        }
        if (existeLaPropiedad(ip)) {
            TituloPropiedad propiedad = propiedades.get(ip);
            if (propiedad.vender(this)) {
                propiedades.remove(ip);
                Diario.getInstance().ocurreEvento("Propiedad vendida: " + propiedad.getNombre());
                return true;
            }
        }
        return false;
    }

    public boolean cancelarHipoteca(int ip) {
        if (encarcelado) return false;

        if (existeLaPropiedad(ip)) {
            TituloPropiedad propiedad = propiedades.get(ip);
            boolean resultado = propiedad.cancelarHipoteca(this);
            if (resultado) {
                Diario.getInstance().ocurreEvento("Jugador " + nombre + " cancela hipoteca de " + propiedad.getNombre());
            }
            return resultado;
        }
        return false;
    }

    public boolean hipotecar(int ip) {
        if (encarcelado) return false;

        if (existeLaPropiedad(ip)) {
            TituloPropiedad propiedad = propiedades.get(ip);
            boolean resultado = propiedad.hipotecar(this);
            if (resultado) {
                Diario.getInstance().ocurreEvento("Jugador " + nombre + " hipoteca " + propiedad.getNombre());
            }
            return resultado;
        }
        return false;
    }

    public boolean construirCasa(int ip) {
        if (encarcelado) return false;

        boolean result = false;
        if (existeLaPropiedad(ip)) {
            TituloPropiedad propiedad = propiedades.get(ip);
            if (puedoEdificarCasa(propiedad)) {
                result = propiedad.construirCasa(this);
                if (result) {
                    Diario.getInstance().ocurreEvento("Jugador " + nombre + " construye casa en " + propiedad.getNombre());
                }
            }
        }
        return result;
    }

    public boolean construirHotel(int ip) {
        if (encarcelado) return false;

        boolean result = false;
        if (existeLaPropiedad(ip)) {
            TituloPropiedad propiedad = propiedades.get(ip);
            if (puedoEdificarHotel(propiedad)) {
                result = propiedad.construirHotel(this);
                if (result) {
                    Diario.getInstance().ocurreEvento("Jugador " + nombre + " construye hotel en " + propiedad.getNombre());
                }
            }
        }
        return result;
    }

    private boolean puedoEdificarCasa(TituloPropiedad propiedad) {
        return puedoGastar(propiedad.getPrecioEdificar()) &&
                propiedad.getNumCasas() < Jugador.CasasMax;
    }

    private boolean puedoEdificarHotel(TituloPropiedad propiedad) {
        return puedoGastar(propiedad.getPrecioEdificar()) &&
                propiedad.getNumHoteles() < Jugador.HotelesMax &&
                propiedad.getNumCasas() >= Jugador.CasasPorHotel;
    }

    // --- Override Methods ---

    @Override
    public int compareTo(Jugador otro) {
        return Float.compare(this.saldo, otro.saldo);
    }

    @Override
    public String toString() {
        return nombre + " (Saldo: " + saldo + ", Casilla: " + numCasillaActual + ", Propiedades: " + propiedades.size() + ")";
    }
}