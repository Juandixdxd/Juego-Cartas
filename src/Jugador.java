import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JPanel;

public class Jugador {

    private final int TOTAL_CARTAS = 10;
    private final int MARGEN_SUPERIOR = 10;
    private final int MARGEN_IZQUIERDA = 10;
    private final int DISTANCIA_CARTAS = 40;

    private Cartas[] cartas = new Cartas[TOTAL_CARTAS];
    private Random r = new Random();

    public void repartir() {
        for (int i = 0; i < cartas.length; i++) {
            cartas[i] = new Cartas(r);
        }
    }

    public void mostrar(JPanel pnl) {
        pnl.removeAll();
        pnl.setLayout(null);
        int posicion = MARGEN_IZQUIERDA + DISTANCIA_CARTAS * (TOTAL_CARTAS - 1);
        for (Cartas carta : cartas) {
            carta.mostrar(posicion, MARGEN_SUPERIOR, pnl);
            posicion -= DISTANCIA_CARTAS;
        }
        pnl.repaint();
    }

    public String getGrupos() {
        int[] contadores = new int[NombreCarta.values().length];

        for (Cartas carta : cartas) {
            contadores[carta.getNombre().ordinal()]++;
        }

        String grupos = "";
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                grupos += Grupo.values()[contadores[i]] + " de " + NombreCarta.values()[i] + "\n";
            }
        }
        return grupos.isEmpty() ? "No hay grupos" : "Se encontraron los siguientes grupos:\n" + grupos;
    }
        public int getPuntaje() {
        if (cartas == null || cartas.length == 0) return 0;

        int[] contadores = new int[NombreCarta.values().length];
        for (Cartas c : cartas) {
            if (c == null) continue;
            contadores[c.getNombre().ordinal()]++;
        }

        boolean[] esFigura = new boolean[NombreCarta.values().length];
        for (int i = 0; i < contadores.length; i++) {
            if (contadores[i] >= 2) {
                esFigura[i] = true; 
            }
        }

        int puntaje = 0;
        for (Cartas c : cartas) {
            if (c == null) continue;
            int idx = c.getNombre().ordinal();
            if (esFigura[idx]) continue; 

            // asignar valor según la regla: AS,JACK,QUEEN,KING = 10; resto = número
            NombreCarta nc = c.getNombre();
            switch (nc) {
                case AS:
                case JACK:
                case QUEEN:
                case KING:
                    puntaje += 10;
                    break;
                default:
                    puntaje += (nc.ordinal() + 1);
                    break;
            }
        }

        return puntaje;
    }
    public String getEscalerasPorPinta(int minLength) {
    if (minLength < 2) minLength = 2;

    boolean[][] presencia = new boolean[Pinta.values().length][NombreCarta.values().length];

    for (Cartas c : cartas) {
        if (c == null) continue;
        int pintaIdx = c.getPinta().ordinal();
        int nombreIdx = c.getNombre().ordinal();
        presencia[pintaIdx][nombreIdx] = true;
    }

    StringBuilder resultado = new StringBuilder();

    for (int p = 0; p < presencia.length; p++) {
        boolean[] arr = presencia[p];
        int start = -1;
        int length = 0;
        List<String> escaleras = new ArrayList<>();

        for (int i = 0; i < arr.length; i++) {
            if (arr[i]) {
                if (start == -1) {
                    start = i;
                    length = 1;
                } else {
                    length++;
                }
            } else {
                if (start != -1 && length >= minLength) {
                    escaleras.add(construirSecuenciaTexto(start, length));
                }
                start = -1;
                length = 0;
            }
        }
        if (start != -1 && length >= minLength) {
            escaleras.add(construirSecuenciaTexto(start, length));
        }

        if (!escaleras.isEmpty()) {
            for (String s : escaleras) {
                resultado.append("Escalera de ").append(Pinta.values()[p].name())
                         .append(" (long ").append(s.split(",").length).append("): ")
                         .append(s).append("\n");
            }
        }
    }

    return resultado.length() == 0 ? "No hay escaleras de la misma pinta" : resultado.toString();
}

private String construirSecuenciaTexto(int start, int length) {
    StringBuilder sb = new StringBuilder();
    for (int k = 0; k < length; k++) {
        if (k > 0) sb.append(",");
        sb.append(NombreCarta.values()[start + k].name());
    }
    return sb.toString();
}
}