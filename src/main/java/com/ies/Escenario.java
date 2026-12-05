package com.ies;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Panel principal de juego que gestiona al jugador, los objetos que caen y la partida.
 */
public class Escenario extends JPanel {

    /** Ancho fijo del área de juego en píxeles. */
    public static final int ANCHO = 600;
    /** Alto fijo del área de juego en píxeles. */
    public static final int ALTO = 400;
    /** Coordenada vertical a partir de la que se considera que un objeto llegó al suelo. */
    public static final int SUELO_Y = 280;

    /** Jugador que participa en la partida actual. */
    private final Jugador jugador = new Jugador(275, SUELO_Y);
    /** Objetos que están cayendo en el escenario. */
    private final List<ObjetoCayendo> objetos = new ArrayList<>();
    /** Generador de valores aleatorios para la aparición de objetos. */
    private final Random rnd = new Random();
    /** Capa mostrada al finalizar la partida. */
    private final JLabel overlay = new JLabel("", SwingConstants.CENTER);
    /** Imagen de fondo del área de juego. */
    private final Image fondo = Assets.imagen(Assets.FONDO_JUEGO);

    /** Vidas disponibles del jugador. */
    private int vidas;
    /** Puntuación obtenida en la partida actual. */
    private int puntos;
    /** Nivel actual, calculado a partir de la puntuación. */
    private int nivel;
    /** Mayor puntuación alcanzada desde que se abrió la aplicación. */
    private int record;
    /** Actualizaciones transcurridas desde la última generación de objeto. */
    private int contadorSpawn;
    /** Indica que la partida ha terminado. */
    private boolean gameOver;

    /**
     * Crea el escenario, sus elementos visuales y la capa de fin de partida.
     */
    public Escenario() {
        super(null);
        setPreferredSize(new Dimension(ANCHO, ALTO));
        setBackground(new Color(15, 10, 35));

        JLabel suelo = new JLabel(Assets.icono(Assets.SUELO, ANCHO, 80));
        suelo.setOpaque(true);
        suelo.setBackground(new Color(255, 0, 140));
        suelo.setBounds(0, SUELO_Y + 40, ANCHO, 80);
        add(suelo);
        add(jugador);

        overlay.setBounds(0, 0, ANCHO, ALTO);
        overlay.setFont(new Font("Monospaced", Font.BOLD, 28));
        overlay.setForeground(Color.YELLOW);
        overlay.setIcon(Assets.icono(Assets.GAME_OVER, 300, -1));
        overlay.setHorizontalTextPosition(SwingConstants.CENTER);
        overlay.setVerticalTextPosition(SwingConstants.BOTTOM);
        overlay.setVisible(false);
        overlay.addMouseListener(new MouseAdapter() {
            /**
             * Reinicia la partida cuando el usuario pulsa el aviso de fin de juego.
             *
             * @param e evento de pulsación del ratón
             */
            @Override public void mousePressed(MouseEvent e) { reiniciar(); }
        });
        add(overlay, 0);
    }

    /** {@inheritDoc} Dibuja la imagen de fondo del escenario. */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (fondo != null) g.drawImage(fondo, 0, 0, getWidth(), getHeight(), this);
    }

    /**
     * Obtiene el jugador gestionado por el escenario.
     *
     * @return jugador de la partida
     */
    public Jugador getJugador() {
        return jugador;
    }

    /** Restablece el escenario y comienza una partida nueva. */
    public void reiniciar() {
        objetos.forEach(this::remove);
        objetos.clear();
        vidas = 3;
        puntos = 0;
        nivel = 1;
        contadorSpawn = 0;
        gameOver = false;
        jugador.reiniciar(275);
        overlay.setVisible(false);
    }

    /**
     * Genera el texto que se muestra en el marcador de la interfaz.
     *
     * @return representación de vidas, puntos, nivel y récord
     */
    public String getTextoHUD() {
        return "❤️ " + vidas + "  |  ⭐ " + puntos + "  |  🆙 NIV " + nivel + "  |  🏆 " + record;
    }

    /**
     * Ejecuta un ciclo de juego: mueve entidades, crea objetos y procesa impactos.
     */
    public void actualizar() {
        if (gameOver) return;

        jugador.actualizar(getWidth());

        nivel = 1 + puntos / 10;
        if (++contadorSpawn >= Math.max(8, 28 - nivel * 2)) {
            contadorSpawn = 0;
            generarObjeto();
        }

        for (int i = objetos.size() - 1; i >= 0; i--) {
            ObjetoCayendo obj = objetos.get(i);
            obj.actualizar();

            if (obj.colisionaCon(jugador)) {
               if (obj.colisionaCon(jugador)) {
                        if (obj.getTipo() == ObjetoCayendo.Tipo.PELIGRO) {
                            if (jugador.esInvulnerable()) continue;
                            vidas--;
                            jugador.hacerInvulnerable(60);
                        } else if (obj.getTipo() == ObjetoCayendo.Tipo.VIDA) {
                    vidas = Math.min(5, vidas + 1);
                } else {
                    puntos += 5;
                }
            }
                quitar(obj, i);
                if (vidas <= 0) terminarJuego();
            } else if (obj.getY() >= SUELO_Y) {
                if (obj.getTipo() == ObjetoCayendo.Tipo.PELIGRO) puntos++;
                quitar(obj, i);
            }
        }
        repaint();
    }

    /**
     * Elimina un objeto tanto de la interfaz como de la colección lógica.
     *
     * @param obj objeto visual que se elimina
     * @param indice posición del objeto en la lista de objetos activos
     */
    private void quitar(ObjetoCayendo obj, int indice) {
        remove(obj);
        objetos.remove(indice);
    }

    /**
     * Crea un objeto aleatorio y lo incorpora al escenario.
     */
    private void generarObjeto() {
        int x = rnd.nextInt(ANCHO - 70) + 10;
        int azar = rnd.nextInt(100);
        ObjetoCayendo obj;

        if (azar < 6 && vidas < 5) {
            obj = new ObjetoCayendo(ObjetoCayendo.Tipo.VIDA, "❤️", Assets.VIDA, x, 5, 45);
        } else if (azar < 13) {
            obj = new ObjetoCayendo(ObjetoCayendo.Tipo.ESTRELLA, "⭐", Assets.ESTRELLA, x, 6, 45);
        } else {
            String[] peligros = {"🧱", "🪨", "🔨", "💣", "☄️"};
            int velY = rnd.nextInt(5) + 5 + Math.min(nivel, 8) / 2;
            int i = rnd.nextInt(peligros.length);
            obj = new ObjetoCayendo(ObjetoCayendo.Tipo.PELIGRO, peligros[i], Assets.PELIGROS[i], x, velY, 45);
        }
        objetos.add(obj);
        add(obj, 0);
    }

    /**
     * Marca la partida como terminada, actualiza el récord y muestra el aviso final.
     */
    private void terminarJuego() {
        gameOver = true;
        record = Math.max(record, puntos);
        overlay.setText("<html><center>💥 GAME OVER 💥<br><br>Puntos: " + puntos
                + "<br>Récord: " + record
                + "<br><br><font size=4>👆 Toca la pantalla para reiniciar</font></center></html>");
        overlay.setVisible(true);
    }
}
