package com.ies;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.border.LineBorder;

/**
 * Panel con los controles táctiles o de ratón para mover al jugador lateralmente.
 */
public class PanelControles extends JPanel {

    /**
     * Crea el panel de controles asociado a un jugador.
     *
     * @param jugador jugador cuyos indicadores de movimiento se actualizan
     */
    public PanelControles(Jugador jugador) {
        super(new GridLayout(1, 2, 5, 5));
        setBackground(Color.BLACK);
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setPreferredSize(new Dimension(0, 80));

        add(crearBoton("← IZQUIERDA", Assets.BTN_IZQ,
                () -> jugador.movIzq = true, () -> jugador.movIzq = false));
        add(crearBoton("DERECHA →", Assets.BTN_DER,
                () -> jugador.movDer = true, () -> jugador.movDer = false));
    }

    /**
     * Construye un botón de control que activa una acción al pulsarlo y otra al soltarlo.
     *
     * @param texto texto alternativo del botón
     * @param sprite recurso gráfico del botón
     * @param alPulsar acción que se ejecuta al presionar el botón
     * @param alSoltar acción que se ejecuta al liberar o abandonar el botón
     * @return botón de control configurado
     */
    private JButton crearBoton(String texto, String sprite, Runnable alPulsar, Runnable alSoltar) {
        JButton b = new JButton(texto);
        b.setFont(new Font(Font.DIALOG, Font.BOLD, 20));
        b.setFocusable(false);
        b.setBorder(new LineBorder(Color.CYAN, 3));
        Assets.iconoBoton(b, sprite, 285, 70);
        b.addMouseListener(new MouseAdapter() {
            /**
             * Activa el movimiento asociado al botón.
             *
             * @param e evento de pulsación del ratón
             */
            @Override public void mousePressed(MouseEvent e) { alPulsar.run(); }
            /**
             * Detiene el movimiento asociado al botón.
             *
             * @param e evento de liberación del ratón
             */
            @Override public void mouseReleased(MouseEvent e) { alSoltar.run(); }
            /**
             * Detiene el movimiento si el puntero abandona el botón.
             *
             * @param e evento de salida del ratón
             */
            @Override public void mouseExited(MouseEvent e) { alSoltar.run(); }
        });
        return b;
    }
}
