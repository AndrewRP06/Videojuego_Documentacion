package com.ies;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.GridBagLayout;
import java.awt.Image;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.Box;
import javax.swing.border.LineBorder;

/**
 * Muestra el menú inicial con las opciones para iniciar una partida o salir.
 */
public class MenuInicio extends JPanel {

    /** Color de fondo usado cuando no se puede cargar la imagen del menú. */
    private static final Color FONDO = new Color(15, 10, 35);
    /** Color neón cian de la interfaz. */
    private static final Color CIAN = new Color(0, 255, 255);
    /** Color neón amarillo de la interfaz. */
    private static final Color AMARILLO = new Color(255, 230, 0);

    /** Imagen de fondo del menú. */
    private final Image fondo = Assets.imagen(Assets.FONDO_MENU);

    /**
     * Crea el menú y conecta sus botones con las acciones recibidas.
     *
     * @param alJugar acción que inicia la partida
     * @param alSalir acción que cierra la aplicación
     */
    public MenuInicio(Runnable alJugar, Runnable alSalir) {
        setLayout(new GridBagLayout());
        setBackground(FONDO);
        setPreferredSize(new Dimension(Escenario.ANCHO, 530));

        JPanel caja = new JPanel();
        caja.setOpaque(false);
        caja.setLayout(new BoxLayout(caja, BoxLayout.Y_AXIS));

        caja.add(crearBoton("JUGAR", AMARILLO, Assets.BTN_JUGAR, alJugar));
        caja.add(Box.createVerticalStrut(12));
        caja.add(crearBoton("SALIR", CIAN, Assets.BTN_SALIR, alSalir));
        add(caja);
    }

    /** {@inheritDoc} Dibuja el fondo del menú antes que sus componentes. */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fondo != null) g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
    }

    /**
     * Crea un botón de menú con aspecto neón y una acción asociada.
     *
     * @param texto texto alternativo mostrado si el sprite no existe
     * @param neon color de los elementos decorativos del botón
     * @param sprite recurso gráfico del botón
     * @param accion acción que se ejecuta al pulsar el botón
     * @return botón de menú configurado
     */
    private JButton crearBoton(String texto, Color neon, String sprite, Runnable accion) {
        JButton b = new JButton(texto);
        b.setFont(new Font(Font.DIALOG, Font.BOLD, 24));
        b.setFocusable(false);
        b.setBackground(new Color(20, 20, 35));
        b.setForeground(neon);
        b.setBorder(new LineBorder(neon, 3));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        Dimension d = new Dimension(280, 60);
        b.setPreferredSize(d);
        b.setMaximumSize(d);
        Assets.iconoBoton(b, sprite, 280, 60);
        b.addActionListener(e -> accion.run());
        return b;
    }
}
