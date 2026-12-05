# Lluvia Mortal

Videojuego de escritorio desarrollado en Java y Swing. El objetivo es mover al personaje de izquierda a derecha para esquivar los peligros que caen del cielo, recoger estrellas y recuperar vidas.

## Características

- Menú inicial con opciones para jugar o salir.
- Controles visuales para mover al jugador lateralmente.
- Peligros, estrellas y vidas que aparecen de forma aleatoria.
- Sistema de vidas, puntos, nivel, récord e invulnerabilidad temporal tras recibir daño.
- Pantalla de fin de partida y reinicio pulsando sobre ella.

## Requisitos

- Java Development Kit (JDK) 17 o superior.
- Apache Maven 3.8 o superior, si se ejecuta mediante Maven.

## Ejecución

Desde la carpeta del proyecto (`demo`), compila y ejecuta:

```bash
mvn compile
mvn exec:java -Dexec.mainClass=com.ies.JuegoLluviaMortal
```

También puede ejecutarse la clase `com.ies.JuegoLluviaMortal` directamente desde un IDE configurado con JDK 17.

Para generar el paquete del proyecto:

```bash
mvn package
```

## Controles

- Mantén pulsado **← IZQUIERDA** para desplazarte a la izquierda.
- Mantén pulsado **DERECHA →** para desplazarte a la derecha.
- Cuando aparezca la pantalla de *Game Over*, pulsa sobre ella para comenzar otra partida.

## Mecánica de juego

| Elemento | Efecto |
| --- | --- |
| Peligro | Resta una vida si el jugador no es invulnerable. Si llega al suelo sin impactar, suma un punto. |
| Vida | Recupera una vida, hasta un máximo de cinco. |
| Estrella | Añade cinco puntos. |

El nivel aumenta cada diez puntos; al subir de nivel aparecen objetos con más frecuencia. La partida termina al quedarse sin vidas y el récord se conserva mientras la aplicación permanece abierta.

## Estructura

```text
src/main/java/com/ies/
├── JuegoLluviaMortal.java  # Ventana y bucle principal
├── Escenario.java          # Lógica de la partida
├── Jugador.java            # Movimiento y estado del jugador
├── ObjetoCayendo.java      # Objetos que caen
├── Personaje.java          # Clase base de entidades visibles
├── MenuInicio.java         # Menú principal
├── PanelControles.java     # Botones de movimiento
└── Assets.java             # Carga de recursos gráficos

src/main/resources/assets/  # Imágenes del juego
```

## Documentación

Todas las clases, atributos y métodos del código fuente incluyen comentarios Javadoc en español. Puede generarse la documentación HTML con:

```bash
mvn javadoc:javadoc
```
