package com.ies;

import java.awt.Font;
import java.awt.Rectangle;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

/**
 * Representa una entidad visible del juego con posición, imagen y zona de colisión.
 */
public class Personaje extends JLabel {

    /**
     * Crea un personaje en una posición y con un tamaño determinados.
     * Si no se localiza el sprite se muestra el emoji indicado como alternativa.
     *
     * @param emoji símbolo de respaldo cuando no hay imagen disponible
     * @param sprite nombre del archivo de imagen
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     * @param ancho ancho del personaje en píxeles
     * @param alto alto del personaje en píxeles
     */
    public Personaje(String emoji, String sprite, int x, int y, int ancho, int alto) {
        super("", SwingConstants.CENTER);
        ImageIcon icono = Assets.icono(sprite, ancho, alto);
        if (icono != null) {
            setIcon(icono);
        } else {
            setText(emoji);
            setFont(new Font("Segoe UI Emoji", Font.PLAIN, 32));
        }
        setBounds(x, y, ancho, alto);
    }

    /**
     * Desplaza el personaje respecto a su posición actual.
     *
     * @param dx desplazamiento horizontal en píxeles
     * @param dy desplazamiento vertical en píxeles
     */
    public void mover(int dx, int dy) {
        setLocation(getX() + dx, getY() + dy);
    }

    /**
     * Obtiene una caja de colisión ligeramente menor que el área visible.
     *
     * @return rectángulo usado para detectar impactos
     */
    public Rectangle getHitbox() {
        Rectangle b = getBounds();
        b.grow(-8, -8);
        return b;
    }

    /**
     * Comprueba si este personaje se solapa con otro.
     *
     * @param otro personaje contra el que se comprueba la colisión
     * @return {@code true} si ambas cajas de colisión se intersectan
     */
    public boolean colisionaCon(Personaje otro) {
        return getHitbox().intersects(otro.getHitbox());
    }
}
