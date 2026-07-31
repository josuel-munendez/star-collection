## **Star Collection – El Desafío** 

En la institución _Tecnova Academy_ , los estudiantes del programa de desarrollo de software han sido seleccionados para participar en un reto académico llamado Star Collection, un juego de estrategia basado en cartas de autos de alto rendimiento. 

##  **Cada carta representa un auto y contiene información técnica relevante:** 

Marca 

Capacidad (cc) 

Motor 

Caballos de fuerza 

Velocidad máxima 

##  **Cada participante inscrito debe contar con:** 

Código único de jugador 

Alias gamer 

Récord de victorias 

Récord de derrotas 

##  **Dinámica del juego** 

El juego puede ser jugado por 2 a 6 participantes. 

Existe una colección de 100 cartas almacenadas en un archivo 

Las cartas deben ser cargadas, barajadas y almacenadas en una cola 

A cada jugador se le reparten 7 cartas iniciales 

##  **Desarrollo de la partida** 

En cada ronda: 

Cada jugador toma la carta superior de su pila 

Un jugador selecciona un atributo 

Todos comparan ese atributo 

El valor más alto gana la ronda 

##  **Reglas especiales** 

En caso de empate: 

Los jugadores empatados sacan otra carta 

Comparan nuevamente el mismo atributo 

Continúan hasta desempatar 

Los jugadores que pierden: 

Deben robar una carta de la cola 

##  **Condición de victoria** 

|**Jugadores**|**Cartas para ganar**|
|---|---|
|2|14|
|3|21|
|4|28|
|5|35|
|6|42|

##  **Resultado final** 

El jugador ganador incrementa su récord de victorias 

Los demás jugadores incrementan su récord de derrotas 

##  **Desafío para los estudiantes** 

Desarrollar un sistema que: 

Lea cartas desde un archivo 

Maneje estructuras de datos (colas y pilas) 

Modele objetos como Jugador y Carta 

Simule rondas del juego 

Gestione empates 

Determine el ganador 

Actualice el récord de jugadores