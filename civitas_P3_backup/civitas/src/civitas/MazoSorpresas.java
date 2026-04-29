package civitas;

import java.util.ArrayList;
import java.util.Collections;

public class MazoSorpresas {
    private ArrayList<Sorpresa> sorpresas;
    private boolean barajada;
    private int usadas;
    private boolean debug;
    private Sorpresa ultimaSorpresa;
    private ArrayList<Sorpresa> cartasEspeciales;

    public MazoSorpresas(boolean debug) {
        this.debug = debug;
        sorpresas = new ArrayList<>();
        cartasEspeciales = new ArrayList<>();
        barajada = false;
        usadas = 0;
        if (debug) {
            Diario.getInstance().ocurreEvento("Debug activado en MazoSorpresas");
        }
    }

    public MazoSorpresas() {
        this(false);
    }

    public void alMazo(Sorpresa sorpresa) {
        if (!barajada) {
            sorpresas.add(sorpresa);
        }
    }

    public Sorpresa siguiente() {
        if (!barajada || usadas == sorpresas.size()) {
            if (!debug) {
                Collections.shuffle(sorpresas);
            }
            usadas = 0;
            barajada = true;
        }
        usadas++;
        ultimaSorpresa = sorpresas.remove(0);
        sorpresas.add(ultimaSorpresa);
        return ultimaSorpresa;
    }

    public void inhabilitarCartaEspecial(Sorpresa sorpresa) {
        if (sorpresas.contains(sorpresa)) {
            sorpresas.remove(sorpresa);
            cartasEspeciales.add(sorpresa);
            Diario.getInstance().ocurreEvento("Carta especial inhabilitada");
        }
    }

    public void habilitarCartaEspecial(Sorpresa sorpresa) {
        if (cartasEspeciales.contains(sorpresa)) {
            cartasEspeciales.remove(sorpresa);
            sorpresas.add(sorpresa);
            Diario.getInstance().ocurreEvento("Carta especial habilitada");
        }
    }

    public Sorpresa getUltimaSorpresa() {
        return ultimaSorpresa;
    }
}