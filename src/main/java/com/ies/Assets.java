package com.ies;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

/**
 * Centraliza los nombres y la carga de los recursos gráficos del videojuego.
 */
public class Assets {

    /** Nombre del sprite del jugador. */
    public static final String JUGADOR = "jugador.png";
    /** Nombre del fondo de la pantalla de juego. */
    public static final String FONDO_JUEGO = "fondo_juego.png";
    /** Nombre del fondo del menú principal. */
    public static final String FONDO_MENU = "fondo_menu.png";
    /** Nombre de la imagen del suelo. */
    public static final String SUELO = "suelo.png";
    /** Nombre de la imagen del logotipo. */
    public static final String LOGO = "logo.png";
    /** Nombre de la imagen que representa una vida extra. */
    public static final String VIDA = "vida.png";
    /** Nombre de la imagen que representa una estrella. */
    public static final String ESTRELLA = "antorcha.png";
    /** Nombre de la imagen del botón de movimiento a la izquierda. */
    public static final String BTN_IZQ = "btn_izq.png";
    /** Nombre de la imagen del botón de sprint. */
    public static final String BTN_SPRINT = "btn_sprint.png";
    /** Nombre de la imagen del botón de movimiento a la derecha. */
    public static final String BTN_DER = "btn_der.png";
    /** Nombre de la imagen del botón para iniciar una partida. */
    public static final String BTN_JUGAR = "btn_jugar.png";
    /** Nombre de la imagen del botón para salir. */
    public static final String BTN_SALIR = "btn_salir.png";
    /** Nombre de la imagen mostrada al terminar la partida. */
    public static final String GAME_OVER = "game_over.png";
    /** Nombre del icono de la ventana de la aplicación. */
    public static final String ICONO_VENTANA = "icono_ventana.png";
    /** Sprites disponibles para los objetos peligrosos que caen. */
    public static final String[] PELIGROS = {
        "barril.png", "barril2.png", "barril3.png", "barril_roto.png", "poste.png"
    };

    /**
     * Carga una imagen del directorio de recursos.
     *
     * @param nombre nombre del archivo dentro de {@code /assets}
     * @return la imagen cargada, o {@code null} si el recurso no existe
     */
    public static Image imagen(String nombre) {
        URL url = Assets.class.getResource("/assets/" + nombre);
        return url == null ? null : new ImageIcon(url).getImage();
    }

    /**
     * Asigna a un botón un icono escalado y elimina su aspecto estándar.
     *
     * @param boton botón que se personaliza
     * @param nombre nombre del recurso gráfico
     * @param ancho ancho deseado del icono en píxeles
     * @param alto alto deseado del icono en píxeles
     */
    public static void iconoBoton(JButton boton, String nombre, int ancho, int alto) {
        ImageIcon icono = icono(nombre, ancho, alto);
        if (icono == null) return;
        boton.setText(null);
        boton.setIcon(icono);
        boton.setBorderPainted(false);
        boton.setContentAreaFilled(false);
        boton.setFocusPainted(false);
    }

    /**
     * Carga y escala una imagen para usarla como icono de Swing.
     *
     * @param nombre nombre del recurso gráfico
     * @param ancho ancho deseado del icono en píxeles
     * @param alto alto deseado del icono en píxeles; {@code -1} conserva la proporción
     * @return el icono escalado, o {@code null} si no se pudo cargar la imagen
     */
    public static ImageIcon icono(String nombre, int ancho, int alto) {
        Image img = imagen(nombre);
        return img == null ? null : new ImageIcon(img.getScaledInstance(ancho, alto, Image.SCALE_FAST));
    }
}
