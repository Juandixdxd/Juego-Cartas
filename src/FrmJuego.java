import java.awt.Color;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTabbedPane;

public class FrmJuego extends JFrame {

    JPanel pnlJugador1, pnlJugador2;
    Jugador jugador1 = new Jugador();
    Jugador jugador2 = new Jugador();
    JTabbedPane tpJugadores;
    JLabel lblPuntaje;
    JLabel lblGanador; // nuevo label para mostrar el ganador

    public FrmJuego() {
        setSize(500, 300);
        setTitle("Juegos al Apuntado!");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        JButton btnRepartir = new JButton("Repartir");
        btnRepartir.setBounds(10, 10, 100, 25);
        add(btnRepartir);

        JButton btnVerificar = new JButton("Verificar");
        btnVerificar.setBounds(120, 10, 100, 25);
        add(btnVerificar);

        lblPuntaje = new JLabel("Puntaje: 0");
        lblPuntaje.setBounds(230, 10, 120, 25);
        add(lblPuntaje);

        lblGanador = new JLabel("Ganador: -");
        lblGanador.setBounds(360, 10, 120, 25);
        add(lblGanador);

        tpJugadores = new JTabbedPane();
        tpJugadores.setBounds(10, 50, 460, 200);
        add(tpJugadores);

        pnlJugador1 = new JPanel();
        pnlJugador1.setBackground(new Color(0, 255, 0));

        pnlJugador2 = new JPanel();
        pnlJugador2.setBackground(new Color(0, 255, 255));

        tpJugadores.addTab("Martín Estrada Contreras", pnlJugador1);
        tpJugadores.addTab("Raúl Vidal", pnlJugador2);

        // eventos
        btnRepartir.addActionListener(e -> {
            repartir();
        });

        btnVerificar.addActionListener(e -> {
            verificar();
        });

    }

    private void repartir() {
        jugador1.repartir();
        jugador2.repartir();

        jugador1.mostrar(pnlJugador1);
        jugador2.mostrar(pnlJugador2);
        lblPuntaje.setText("Puntaje: 0");
        lblGanador.setText("Ganador: -"); // reiniciar ganador al repartir
    }

    private void verificar() {
        // calcular puntajes de ambos jugadores
        int puntaje1 = jugador1.getPuntaje();
        int puntaje2 = jugador2.getPuntaje();

        // determinar ganador por menor puntaje
        String ganadorTexto;
        if (puntaje1 < puntaje2) {
            ganadorTexto = "Gana Martín Estrada Contreras (menor puntaje: " + puntaje1 + ")";
        } else if (puntaje2 < puntaje1) {
            ganadorTexto = "Gana Raúl Vidal (menor puntaje: " + puntaje2 + ")";
        } else {
            ganadorTexto = "Empate (ambos con puntaje: " + puntaje1 + ")";
        }

        // actualizar label de ganador visible
        lblGanador.setText("Ganador: " + (puntaje1 < puntaje2 ? "Martín" : puntaje2 < puntaje1 ? "Raúl" : "Empate"));

        // mostrar información detallada según la pestaña seleccionada
        if (tpJugadores.getSelectedIndex() == 0) {
            String grupos = jugador1.getGrupos();
            String escaleras = jugador1.getEscalerasPorPinta(4);
            lblPuntaje.setText("Puntaje: " + puntaje1); // actualizar label con puntaje del jugador seleccionado
            String mensaje = grupos + "\n\n" + escaleras + "\n\nPuntaje: " + puntaje1 + "\n\n" + ganadorTexto;
            JOptionPane.showMessageDialog(null, mensaje);
        } else {
            String grupos = jugador2.getGrupos();
            String escaleras = jugador2.getEscalerasPorPinta(4);
            lblPuntaje.setText("Puntaje: " + puntaje2);
            String mensaje = grupos + "\n\n" + escaleras + "\n\nPuntaje: " + puntaje2 + "\n\n" + ganadorTexto;
            JOptionPane.showMessageDialog(null, mensaje);
        }
    }

}
