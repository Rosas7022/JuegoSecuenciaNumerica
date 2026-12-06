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

        matriz.mostrarNumeros();
    }

    // Reinicio el juego.
    public void reiniciarJuego() {

        matriz.reiniciarMatriz();
    }
}