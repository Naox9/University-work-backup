package civitas;

import java.util.ArrayList;

public class Diario {
    private static Diario instance = new Diario();
    private ArrayList<String> eventos;

    private Diario() {
        eventos = new ArrayList<>();
    }

    public static Diario getInstance() {
        return instance;
    }

    public void ocurreEvento(String evento) {
        eventos.add(evento);
    }

    public boolean eventosPendientes() {
        return !eventos.isEmpty();
    }

    public String leerEvento() {
        if (!eventos.isEmpty()) {
            return eventos.remove(0);
        }
        return "";
    }
}
