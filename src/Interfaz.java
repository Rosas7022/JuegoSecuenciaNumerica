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

    // Muestro las instrucciones y el numero que sigue.
    public void mostrarInstrucciones(int esperado) {

        app.fill(0);
        app.textSize(16);
        app.textAlign(PApplet.CENTER, PApplet.CENTER);

        app.text("Selecciona los numeros en orden ascendente", 300, 50);

        if (esperado <= 16) {

            app.text("Siguiente numero: " + esperado, 300, 75);
        }
    }

    // Determino el color dependiendo del estado del cuadro.
    public int obtenerColorCuadro(boolean seleccionado,
            boolean hover,
            boolean error) {

        if (seleccionado) {

            // Verde si el numero fue acertado.
            return app.color(138, 255, 169);

        } else if (error) {

            // Rojo si el numero fue seleccionado incorrectamente.
            return app.color(255, 99, 99);

        } else if (hover) {

            // Turquesa mientras el cursor este encima.
            return app.color(97, 255, 210);

        } else {

            // Blanco si no ha sido seleccionado.
            return app.color(255, 250, 250);
        }
    }

    // Muestro el mensaje de victoria y el tiempo final.
    public void mostrarVictoria(int tiempoFinal) {

        // Convierto los milisegundos a segundos.
        float segundos = tiempoFinal / 1000.0f;

        app.fill(0);
        app.textSize(20);
        app.textAlign(PApplet.CENTER, PApplet.CENTER);

        app.text("Felicidades, ganaste!", 300, 610);

        app.text("Tiempo final: " + segundos + " segundos", 300, 630);
    }

    // Dibujo el boton para reiniciar el juego.
    public void dibujarBotonReinicio() {

        // Establezco el color del boton.
        app.fill(38, 59, 64);
        app.stroke(0);

        // Dibujo el rectangulo del boton.
        app.rect(230, 645, 140, 35, 10);

        // Configuro el texto del boton.
        app.fill(255);
        app.textSize(16);
        app.textAlign(PApplet.CENTER, PApplet.CENTER);

        // Muestro el texto en el centro del boton.
        app.text("REINICIAR", 300, 662.5f);
    }

    // Compruebo si el jugador hizo clic dentro del boton.
    public boolean detectarBotonReinicio(int mouseX, int mouseY) {

        // Compruebo los limites horizontales.
        boolean dentroX = mouseX >= 230 && mouseX < 370;

        // Compruebo los limites verticales.
        boolean dentroY = mouseY >= 645 && mouseY < 680;

        // Regreso true si ambas condiciones se cumplen.
        return dentroX && dentroY;
    }
}