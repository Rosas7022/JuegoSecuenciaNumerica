# Juego de Secuencia Numérica

## Descripción del proyecto

Juego interactivo desarrollado en Java utilizando la librería Processing.

El objetivo del juego es seleccionar los números del 1 al 16 en orden ascendente, intentando completar la partida en el menor tiempo posible.

## Funcionalidades

- Matriz de 4 x 4.
- Generación de números aleatorios sin repetir.
- Validación de la secuencia numérica.
- Detección del cursor sobre los cuadros.
- Cambio de color según la selección.
- Cronómetro en tiempo real.
- Registro del mejor tiempo durante la ejecución.
- Mensaje de victoria.
- Reinicio completo de la partida.

## Instrucciones del juego

1. Seleccionar los números en orden ascendente.
2. Los números correctos se pintan de verde.
3. Los números incorrectos se pintan de rojo.
4. El color turquesa indica que el cursor está sobre un cuadro sin marcar.
5. Al seleccionar correctamente los 16 números, termina la partida.
6. Presionar el botón REINICIAR para comenzar nuevamente.

## Tecnologías utilizadas

- Java.
- Processing 4.5.7.
- Visual Studio Code.
- Git.
- GitHub.

## Conceptos de programación aplicados

- Variables y tipos de datos.
- Estructuras condicionales.
- Ciclos while y for.
- Funciones y métodos.
- ArrayList.
- HashMap.
- Collections.shuffle().
- Clases y objetos.
- Constructores.
- Programación modular.

## Estructura del proyecto

| Archivo | Responsabilidad |
|---|---|
| Main.java | Coordinación e integración de los módulos. |
| Matriz.java | Generación y dibujo de los cuadros y números. |
| Logica.java | Validación de las selecciones y secuencia. |
| Cronometro.java | Control del tiempo y registro del récord. |
| Interfaz.java | Diseño gráfico, colores, mensajes y botones. |

## Integrantes y aportaciones

| Integrante | Responsabilidad |
|---|---|
| Rosas Morales Alfredo| Matriz, interfaz gráfica e integración del proyecto. |
| Pérez Hernandez Mario Alberto | Lógica y validación de la secuencia numérica. |
| Nuñez Perez Carlos Adonai| Cronómetro y registro del mejor tiempo. |

## Control de versiones

El proyecto se desarrolló utilizando ramas independientes para organizar las responsabilidades de cada módulo.

- main: versión final del proyecto.
- matriz: desarrollo de la matriz.
- logica: desarrollo de las validaciones.
- cronometro: desarrollo del control del tiempo.
- interfaz: desarrollo de la interfaz gráfica.
- integracion: unión y pruebas de los módulos.

Se realizaron commits para registrar los avances y Pull Requests para integrar el código.

## Requisitos de ejecución

- JDK compatible con la librería Processing utilizada.
- Visual Studio Code.
- Extension Pack for Java.
- Librería core-4.5.7.jar incluida en la carpeta lib.

## Cómo ejecutar el proyecto

1. Descargar o clonar el repositorio.
2. Abrir la carpeta del proyecto en Visual Studio Code.
3. Verificar que la librería Processing esté reconocida.
4. Abrir el archivo src/Main.java.
5. Ejecutar el método main mediante la opción Run.

## Pruebas de funcionamiento

Se realizaron pruebas manuales para comprobar:

- Generación de números sin repetir.
- Selección correcta e incorrecta de números.
- Cambio de colores de los cuadros.
- Funcionamiento del cronómetro.
- Registro del mejor tiempo.
- Detección de victoria.
- Reinicio de la partida.

## Estado del proyecto

Desarrollo e integración finalizados.

## Capturas del juego

### Inicio de la partida
![Inicio](Capturas/inicio%20juego.png)

### Desarrollo de la partida
![Jugando](Capturas/durante%20el%20juego.png)

### Victoria
![Victoria](Capturas/ganador.png)