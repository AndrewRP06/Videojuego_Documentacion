package com.ies;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URL;

import javax.imageio.ImageIO;
import javax.swing.ImageIcon;

/**
 * Personaje controlado por el usuario, con movimiento lateral e invulnerabilidad temporal.
 */
public class Jugador extends Personaje {

    /** Velocidad de desplazamiento horizontal en píxeles por actualización. */
    private static final int VELOCIDAD = 6;
    /** Tamaño cuadrado del sprite del jugador en píxeles. */
    private static final int TAM = 48;
    /** Indica si el sprite original está orientado hacia la derecha. */
    private static final boolean SPRITE_MIRA_DERECHA = true;

    /** Indica que el usuario mantiene pulsado el control de movimiento a la izquierda. */
    public boolean movIzq;
    /** Indica que el usuario mantiene pulsado el control de movimiento a la derecha. */
    public boolean movDer;
    /** Actualizaciones restantes durante las que el jugador no recibe daño. */
    private int invulnerable;
    /** Indica si el jugador está mirando hacia la izquierda. */
    private boolean mirandoIzq;
    /** Icono del jugador orientado a la derecha. */
    private ImageIcon iconoDer;
    /** Icono del jugador orientado a la izquierda. */
    private ImageIcon iconoIzq;

    /**
     * Crea al jugador en la posición indicada.
     *
     * @param x coordenada horizontal inicial
     * @param y coordenada vertical inicial
     */
    public Jugador(int x, int y) {
        super("🏃", Assets.JUGADOR, x, y, TAM, TAM);
        try {
            URL url = Assets.class.getResource("/assets/" + Assets.JUGADOR);
            if (url != null) {
                BufferedImage original = ImageIO.read(url);
                BufferedImage normal = escalar(original, false);
                BufferedImage volteada = escalar(original, true);
                iconoDer = new ImageIcon(SPRITE_MIRA_DERECHA ? normal : volteada);
                iconoIzq = new ImageIcon(SPRITE_MIRA_DERECHA ? volteada : normal);
                setIcon(iconoDer);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Escala un sprite al tamaño del jugador y, opcionalmente, lo refleja horizontalmente.
     *
     * @param src imagen original
     * @param voltear {@code true} para invertir la imagen horizontalmente
     * @return sprite transformado
     */
    private static BufferedImage escalar(BufferedImage src, boolean voltear) {
        BufferedImage out = new BufferedImage(TAM, TAM, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = out.createGraphics();
        if (voltear) g.drawImage(src, TAM, 0, -TAM, TAM, null);
        else g.drawImage(src, 0, 0, TAM, TAM, null);
        g.dispose();
        return out;
    }

    /**
     * Actualiza la orientación, el movimiento y el parpadeo de invulnerabilidad.
     *
     * @param anchoPanel ancho disponible para limitar el desplazamiento del jugador
     */
    public void actualizar(int anchoPanel) {
        if (movIzq && !movDer) mirandoIzq = true;
        else if (movDer && !movIzq) mirandoIzq = false;

        if (iconoDer != null) setIcon(mirandoIzq ? iconoIzq : iconoDer);

        if (movIzq && getX() > 10) mover(-VELOCIDAD, 0);
        if (movDer && getX() + getWidth() < anchoPanel - 10) mover(VELOCIDAD, 0);

        if (invulnerable > 0) {
            invulnerable--;
            setVisible((invulnerable / 5) % 2 == 0);
        } else {
            setVisible(true);
        }
    }

    /**
     * Activa la invulnerabilidad durante un número de actualizaciones.
     *
     * @param ticks duración de la invulnerabilidad
     */
    public void hacerInvulnerable(int ticks) {
        invulnerable = ticks;
    }

    /**
     * Indica si el jugador es inmune al daño en este instante.
     *
     * @return {@code true} si queda al menos una actualización de invulnerabilidad
     */
    public boolean esInvulnerable() {
        return invulnerable > 0;
    }

    /**
     * Restablece el estado del jugador para una partida nueva.
     *
     * @param x nueva coordenada horizontal inicial
     */
    public void reiniciar(int x) {
        setLocation(x, getY());
        movIzq = movDer = false;
        mirandoIzq = false;
        invulnerable = 0;
        if (iconoDer != null) setIcon(iconoDer);
        setVisible(true);
    }
}
