import processing.core.PApplet;

public class Main extends PApplet {

    Matriz matriz;

    public static void main(String[] args) {

        PApplet.main(Main.class.getName());
    }

    // Configuro las dimensiones de la ventana.
    public void settings() {

        size(600, 700);
    }

    // Inicializo mi modulo de la matriz.
    public void setup() {

        matriz = new Matriz(this);

        matriz.crearNumeros();

        matriz.mezclarNumeros();

        matriz.crearCuadrados();
    }
    // Dibujo los elementos del juego.
public void draw() {

    background(127, 199, 199);

    matriz.mostrarNumeros();
}
// Reinicio el juego para comenzar otra partida.
public void reiniciarJuego() {

    matriz.reiniciarMatriz();
}
}