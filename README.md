# Hundir la Flota

Proyecto en Java que sirve como base para desarrollar el juego **Hundir la Flota**. Actualmente incluye una clase para representar barcos y una clase de utilidades con las dimensiones del tablero y otros valores del juego.

> **Estado:** en desarrollo. La versión actual genera e imprime tres barcos aleatorios al iniciar. La lógica completa de la partida todavía no está implementada.

## Requisitos

- Java 25 o posterior.
- Apache Maven.

## Ejecutar

Desde la carpeta raíz del proyecto, compila con Maven:

```bash
mvn compile
```

Después, ejecuta la clase principal `org.example.Main` desde tu IDE. También puedes hacerlo desde la terminal:

```bash
java -cp target/classes org.example.Main
```

La salida muestra tres barcos con valores generados aleatoriamente, como su posición, orientación, longitud y color. El color usa códigos ANSI; algunos terminales pueden no mostrarlos.

## Estructura

```text
src/main/java/org/example/
├── Main.java           # Punto de entrada; crea e imprime tres barcos
├── Barco.java          # Datos y comportamiento inicial de un barco
└── utils/Util.java     # Constantes del tablero, barcos y colores
```

## Configuración actual

- Tablero: 10 filas × 8 columnas.
- Longitud de los barcos: entre 2 y 4 casillas.
- La clase `Barco` permite generar barcos con posición, orientación, longitud y color aleatorios.

## Próximos pasos

- Completar la comprobación de si una casilla pertenece a un barco.
- Implementar el tablero, los turnos y los disparos.
- Añadir la condición de victoria y una interfaz para jugar.

## Tecnologías

- Java
- Maven
