import processing.core.PApplet;

public class Main extends PApplet {

    // Objetos de mis cuatro modulos.
    Matriz matriz;
    Logica logica;
    Cronometro cronometro;
    Interfaz interfaz;

    // Variables de control del juego.
    int numeroEsperado = 1;
    int tiempo = 0;
    int mejorTiempo = -1;

    boolean ganado = false;

    public static void main(String[] args) {

        PApplet.main(Main.class.getName());
    }

    // Configuro las dimensiones de la ventana.
    public void settings() {

        size(600, 700);
    }

    // Inicializo los cuatro modulos.
    public void setup() {

        matriz = new Matriz(this);
        logica = new Logica();
        cronometro = new Cronometro();
        interfaz = new Interfaz(this);

        // Preparo la matriz.
        matriz.crearNumeros();
        matriz.mezclarNumeros();
        matriz.crearCuadrados();

        // Inicio el cronometro.
        cronometro.iniciarTiempo(millis());
    }

    // Dibujo los elementos del juego.
    public void draw() {

        background(127, 199, 199);

        // Actualizo el cronometro.
        tiempo = cronometro.actualizarTiempo(millis());

        // Muestro el titulo y las instrucciones.
        interfaz.mostrarTitulo();
        interfaz.mostrarInstrucciones(numeroEsperado);

        // Dibujo los cuadros y sus colores.
        matriz.dibujarCuadrados(interfaz, numeroEsperado, mouseX, mouseY);

        // Muestro los numeros.
        matriz.mostrarNumeros();

        // Muestro el tiempo.
        fill(0);
        textSize(16);
        textAlign(CENTER, CENTER);

        if (!ganado) {
            text("Tiempo: " + tiempo / 1000.0f + " segundos", 300, 610);
        } else {
            interfaz.mostrarVictoria(tiempo);
        }

        // Muestro el record.
        if (mejorTiempo != -1) {
            textSize(14);
            text("Record: " + mejorTiempo / 1000.0f + " segundos", 300, 690);
        }

        // Dibujo el boton.
        interfaz.dibujarBotonReinicio();
    }

    // Detecto cuando el jugador selecciona un cuadro.
    // Detecto cuando el jugador selecciona un cuadro.
    public void mousePressed() {

        // Compruebo si presione el boton de reinicio.
        if (interfaz.detectarBotonReinicio(mouseX, mouseY)) {

            reiniciarJuego();
            return;
        }

        // Evito continuar jugando despues de ganar.
        if (ganado) {
            return;
        }

        // Detecto el numero seleccionado.
        int numeroSeleccionado = logica.detectarClick(
                mouseX, mouseY, matriz.getCuadros());

        // Compruebo si el numero es correcto.
        if (logica.validarNumero(numeroSeleccionado, numeroEsperado)) {

            numeroEsperado = logica.avanzarSecuencia(numeroEsperado);

            // Compruebo si el jugador gano.
            if (logica.verificarVictoria(numeroEsperado, matriz.totalCuadros)) {

                ganado = true;

                cronometro.detenerTiempo(millis());

                tiempo = cronometro.actualizarTiempo(millis());

                mejorTiempo = cronometro.registrarRecord();
            }

        } else if (numeroSeleccionado > numeroEsperado) {

            // Marco de rojo el numero incorrecto.
            matriz.marcarError(numeroSeleccionado);
        }
    }

    // Reinicio el juego.
    // Reinicio todos los elementos de la partida.
    public void reiniciarJuego() {

        // Revuelvo nuevamente los numeros.
        matriz.reiniciarMatriz();

        // Regreso al numero 1.
        numeroEsperado = logica.reiniciarLogica();

        // Reinicio el cronometro.
        cronometro.reiniciarTiempo();

        tiempo = 0;

        // Permito jugar nuevamente.
        ganado = false;

        // Inicio el cronometro.
        cronometro.iniciarTiempo(millis());
    }
}