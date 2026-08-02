# ⭐ Star Collection

**Star Collection – El Desafío** es un juego de estrategia por turnos basado en cartas de autos de alto rendimiento, desarrollado en Java como proyecto de la asignatura de **Estructuras de Datos**.

El juego implementa desde cero sus propias estructuras de datos (lista enlazada, pila y cola) **sin usar las clases de `java.util`**, además de un sistema de registro e inicio de sesión de jugadores con persistencia en archivos.

---

## 📖 Descripción

En la universidad ***ITM (Instituto Tecnológico Metropolitano)***, los estudiantes del programa de desarrollo de software fueron seleccionados para participar en un reto académico llamado **Star Collection**: un juego de cartas de autos deportivos en el que cada participante compara las fichas técnicas de su auto (capacidad, caballos de fuerza y velocidad máxima) para quedarse con las cartas de sus rivales.

El juego soporta partidas de **2 a 6 jugadores**, ya sean **humanos**, **bots** o una combinación de ambos, con una colección de **100 cartas** cargadas desde un archivo de texto.

---

## 🎮 Características

- ✅ Carga de 100 cartas de autos desde `cartas.txt` (CSV).
- ✅ Barajado del mazo e inserción en una **cola (FIFO)**.
- ✅ Reparto de 7 cartas iniciales a cada jugador, almacenadas en una **pila (LIFO)**.
- ✅ Partidas de 2 a 6 jugadores (humanos y/o bots).
- ✅ Selección de atributo (capacidad, HP o velocidad máxima) por ronda.
- ✅ Sistema de **empates** con desempate automático.
- ✅ Los perdedores roban cartas del mazo.
- ✅ Condición de victoria variable según la cantidad de jugadores.
- ✅ Registro de jugadores, **inicio/cierre de sesión** y perfil.
- ✅ **Ranking global** con victorias, derrotas y rachas.
- ✅ Persistencia de jugadores en `jugadores.txt`.
- ✅ Interfaz gráfica mediante diálogos **Swing (`JOptionPane`)**.
- ✅ Uso exclusivo de estructuras de datos implementadas a mano.

---

## 🏗️ Estructuras de datos implementadas

| Estructura | Clase | Descripción |
|-----------|-------|-------------|
| **Nodo** | `Nodo.java` | Nodo genérico con enlace anterior y siguiente. |
| **Lista enlazada** | `ListaSimple.java` | Lista simplemente enlazada con punteros al inicio y al final. Se usa para jugadores, cartas, participantes y mesas. |
| **Pila (LIFO)** | `Pila.java` | Almacena la mano de cartas de cada jugador. La última carta recibida es la primera que se juega. |
| **Cola (FIFO)** | `Cola.java` | Almacena el mazo barajado de cartas antes del reparto y durante los robos. |

---

## 🕹️ Reglas del juego

1. Se configura la partida con la cantidad de jugadores humanos y bots (total entre 2 y 6).
2. Cada jugador puede **iniciar sesión** con su alias registrado o **jugar como invitado**.
3. Las 100 cartas se barajan y se guardan en la cola del mazo.
4. A cada jugador se le reparten **7 cartas iniciales**.
5. En cada ronda:
   - Cada jugador activo saca la carta superior de su pila.
   - Un jugador (selector) elige el atributo a comparar.
   - Todos comparan ese atributo con su carta en mesa.
   - El valor **más alto gana la ronda** y se lleva todas las cartas del pozo.
6. **Empate:** los jugadores empatados sacan otra carta y vuelven a comparar el mismo atributo hasta desempatar.
7. **Derrota:** los perdedores roban una carta de la cola del mazo (si queda).
8. **Victoria:** gana quien alcanza la meta de cartas según el número de jugadores:

| Jugadores | Cartas para ganar |
|-----------|-------------------|
| 2 | 14 |
| 3 | 21 |
| 4 | 28 |
| 5 | 35 |
| 6 | 42 |

9. Si se agotan las cartas, gana el jugador con mayor cantidad de cartas.
10. El ganador incrementa su récord de victorias; los demás, de derrotas.

---

## 📁 Estructura del proyecto

```
proyecto_estructura_login/
├── pom.xml                          # Configuración Maven
├── src/
│   ├── main/
│   │   ├── java/com/mycompany/finall/
│   │   │   ├── Finall.java          # Punto de entrada y menú principal
│   │   │   ├── Juego.java           # Lógica de las partidas
│   │   │   ├── Carta.java           # Modelo de carta (auto)
│   │   │   ├── Jugador.java         # Modelo de jugador
│   │   │   ├── Nodo.java            # Nodo genérico enlazado
│   │   │   ├── ListaSimple.java     # Lista simplemente enlazada
│   │   │   ├── Pila.java            # Pila (LIFO)
│   │   │   ├── Cola.java            # Cola (FIFO)
│   │   │   ├── GestorJugadores.java # Registro, login, ranking y persistencia
│   │   │   ├── LectorArchivo.java   # Carga de cartas desde archivo
│   │   │   ├── Archivo.java         # Utilidades de lectura/escritura
│   │   │   ├── HistorialPartidas.java
│   │   │   ├── HistorialJugadores.java
│   │   │   └── HistorialCarros.java
│   │   └── resources/
│   │       ├── cartas.txt           # 100 cartas de autos (CSV)
│   │       └── jugadores.txt        # Jugadores registrados (se genera)
└── README.md
```

---

## 🧑‍💻 Menú principal

```
=== STAR COLLECTION ===
1. Jugar
2. Historial de partidas
3. Ver colección de cartas
4. Historial de jugadores
5. Ver ranking global
6. Ver mi perfil
7. Registrar nuevo jugador
8. Iniciar sesión
9. Cerrar sesión
0. Salir
```

---

## 🛠️ Requisitos

- **Java 24** (compilación configurada con `maven.compiler.release=24`).
- **Maven 3.9+** (opcional, solo para compilar el JAR).
- El juego usa una interfaz gráfica con `JOptionPane`, por lo que requiere un entorno gráfico.

---

## 🚀 Cómo ejecutar

### Con Maven

```bash
mvn clean package
java -jar target/finall-1.0-SNAPSHOT.jar
```

### Compilación manual

```bash
javac -d target/classes src/main/java/com/mycompany/finall/*.java
java -cp target/classes com.mycompany.finall.Finall
```

> ⚠️ **Importante:** el juego lee `cartas.txt` y escribe `jugadores.txt` con rutas relativas. Ejecútalo desde la raíz del proyecto para que encuentre los archivos.

---

## 🗂️ Formato de los archivos

### `cartas.txt` (CSV)

```
Marca,Capacidad(cc),Motor,Caballos de fuerza,Velocidad máxima
Ferrari 488,3902,V8,710,340
Lamborghini Aventador,6498,V12,780,355
Bugatti Chiron,7993,W16,1500,420
```

### `jugadores.txt` (separado por `|`)

```
codigo|alias|victorias|derrotas|rachaV|rachaD|maxRachaV|maxRachaD
1|jose|5|1|0|0|0|0
```

---

## 🧑‍🏫 Contexto académico

Este proyecto fue desarrollado como práctica para demostrar el manejo de **estructuras de datos lineales** (listas, pilas y colas) implementadas desde cero, aplicadas a un caso de uso real: la simulación completa de un juego de cartas con persistencia de datos.

---

## 📄 Licencia

Este proyecto se distribuye únicamente con fines **académicos y educativos**.
