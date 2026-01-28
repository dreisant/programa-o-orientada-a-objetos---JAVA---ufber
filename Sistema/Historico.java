package Sistema;

import java.util.ArrayList;
import java.util.List;

public class Historico {
    private static List<Corrida> corridas = new ArrayList<>();

    public static void adicionarCorrida(Corrida corrida) {
        corridas.add(corrida);
    }


    public static List<Corrida> getCorridas() {
        return corridas;
    }

    public static void mostrarTodas() {
        for (Corrida c : corridas) {
            System.out.println("--- Corrida ---");
            System.out.println("Horário: " + c.getHorario());
            System.out.println();
        }
    }
}
