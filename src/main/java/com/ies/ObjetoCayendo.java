package com.ies;

import java.awt.Font;

/**
 * Representa un objeto que desciende por el escenario durante la partida.
 */
public class ObjetoCayendo extends Personaje {

    /** Clasifica el efecto que produce un objeto al tocar al jugador. */
    public enum Tipo {
        /** Resta una vida al jugador. */
        PELIGRO,
        /** Recupera una vida, hasta el máximo permitido. */
        VIDA,
        /** Otorga puntos adicionales. */
        ESTRELLA
    }

    /** Velocidad vertical de caída, en píxeles por actualización. */
    private final int velocidadY;
    /** Tipo de efecto asociado al objeto. */
    private final Tipo tipo;

    /**
     * Crea un objeto que aparece por encima de la pantalla.
     *
     * @param tipo efecto del objeto al colisionar con el jugador
     * @param emoji símbolo de respaldo si no puede cargarse el sprite
     * @param sprite nombre del recurso gráfico
     * @param x posición horizontal inicial
     * @param velocidadY velocidad vertical de caída
     * @param tamano ancho y alto del objeto en píxeles
     */
    public ObjetoCayendo(Tipo tipo, String emoji, String sprite, int x, int velocidadY, int tamano) {
        super(emoji, sprite, x, -50, tamano, tamano);
        setFont(new Font("Segoe UI Emoji", Font.PLAIN, tamano - 10));
        this.tipo = tipo;
        this.velocidadY = velocidadY;
    }

    /** Desplaza el objeto hacia abajo según su velocidad. */
    public void actualizar() {
        mover(0, velocidadY);
    }

    /**
     * Devuelve el tipo de efecto del objeto.
     *
     * @return tipo del objeto
     */
    public Tipo getTipo() {
        return tipo;
    }
}
