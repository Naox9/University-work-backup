package civitas;

import java.util.Random;

public class Dado {
    private Random random;
    private int ultimoResultado;
    private static final int SalidaCarcel = 5;
    private boolean debug;
    private static Dado instance = new Dado();

    private Dado() {
        random = new Random();
        ultimoResultado = 0;
        debug = false;
    }

    public static Dado getInstance() {
        return instance;
    }

    public int tirar() {
        if (!debug) {
            ultimoResultado = random.nextInt(6) + 1;
        } else {
            ultimoResultado = 1;
        }
        return ultimoResultado;
    }

    public boolean salgoDeLaCarcel() {
        return tirar() >= SalidaCarcel;
    }

    public int quienEmpieza(int n) {
        return random.nextInt(n);
    }

    public int getUltimoResultado() {
        return ultimoResultado;
    }

    public void setDebug(boolean d) {
        debug = d;
        Diario.getInstance().ocurreEvento("Debug: " + d);
    }
}