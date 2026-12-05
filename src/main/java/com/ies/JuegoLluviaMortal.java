package com.ies;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;

import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

/**
 * Ventana principal de Lluvia Mortal que organiza el menú, el juego y su bucle.
 */
public class JuegoLluviaMortal extends JFrame {

    /** Identificador de la tarjeta que contiene el menú principal. */
    private static final String MENU = "menu";
    /** Identificador de la tarjeta que contiene la partida. */
    private static final String JUEGO = "juego";

    /** Gestor que permite alternar entre el menú y la partida. */
    private final CardLayout cartas = new CardLayout();
    /** Panel contenedor de las pantallas de la aplicación. */
    private final JPanel contenedor = new JPanel(cartas);
    /** Escenario donde se desarrolla la partida. */
    private final Escenario escenario = new Escenario();
    /** Etiqueta que muestra las estadísticas de la partida. */
    private final JLabel hud = new JLabel();
    /** Temporizador que ejecuta una actualización del juego aproximadamente cada 16 ms. */
    private final Timer bucle = new Timer(16, e -> {
        escenario.actualizar();
        hud.setText(escenario.getTextoHUD());
    });

    /**
     * Configura y muestra la ventana principal del videojuego.
     */
    public JuegoLluviaMortal() {
        setTitle("🕹️ LLUVIA MORTAL - ESQUIVA O MUERE");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        Image icono = Assets.imagen(Assets.ICONO_VENTANA);
        if (icono != null) setIconImage(icono);

        hud.setOpaque(true);
        hud.setBackground(Color.BLACK);
        hud.setForeground(new Color(0, 255, 255));
        hud.setFont(new Font("Monospaced", Font.BOLD, 18));
        hud.setHorizontalAlignment(SwingConstants.CENTER);
        hud.setBorder(BorderFactory.createEmptyBorder(6, 0, 6, 0));

        JPanel panelJuego = new JPanel(new BorderLayout());
        panelJuego.add(hud, BorderLayout.NORTH);
        panelJuego.add(escenario, BorderLayout.CENTER);
        panelJuego.add(new PanelControles(escenario.getJugador()), BorderLayout.SOUTH);

        contenedor.add(new MenuInicio(this::iniciarPartida, () -> System.exit(0)), MENU);
        contenedor.add(panelJuego, JUEGO);
        add(contenedor);

        pack();
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    /** Reinicia el escenario, muestra la pantalla de juego y activa el bucle. */
    private void iniciarPartida() {
        escenario.reiniciar();
        cartas.show(contenedor, JUEGO);
        bucle.start();
    }

    /**
     * Punto de entrada de la aplicación; crea la interfaz en el hilo de eventos de Swing.
     *
     * @param args argumentos de línea de comandos, no utilizados
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(JuegoLluviaMortal::new);
    }
}
