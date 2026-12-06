import processing.core.PApplet;

public class Interfaz {

    PApplet app;

    // Constructor de mi clase Interfaz.
    public Interfaz(PApplet app) {

        this.app = app;
    }

    // Muestro el titulo del juego.
    public void mostrarTitulo() {

        app.fill(0);
        app.textSize(24);
        app.textAlign(PApplet.CENTER, PApplet.CENTER);

        app.text("JUEGO DE SECUENCIA NUMERICA", 300, 25);
    }
}