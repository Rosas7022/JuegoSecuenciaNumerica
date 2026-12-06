import processing.core.PApplet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;

public class Matriz {

    int TOTAL_FILAS = 4;
    int TOTAL_COLUMNAS = 4;

    int totalCuadros = TOTAL_FILAS * TOTAL_COLUMNAS;

    ArrayList<Integer> numeros = new ArrayList<>();
    // Medidas y posiciones de los cuadros.
    int ANCHO = 120;
    int ALTO = 120;
    int offsetX = 52;
    int offsetY = 100;
    int radio = 15;
    int separacion = 5;

    // Lista donde guardo los cuadros.
    ArrayList<HashMap<String, Integer>> quadList = new ArrayList<>();
    PApplet app;

    public Matriz(PApplet app) {

        this.app = app;
    }

    public void crearNumeros() {

        numeros.clear();

        int n = 1;

        while (n <= totalCuadros) {

            numeros.add(n);
            n++;
        }
    }

    // Funcion que revuelve los numeros de la lista.
    public void mezclarNumeros() {

        Collections.shuffle(numeros);
    }

    public void crearCuadrados() {

        // Limpio la lista de cuadros.
        quadList.clear();

        int i = 0;
        int contador = 0;

        // Recorro las filas.
        while (i < TOTAL_FILAS) {

            int j = 0;

            // Recorro las columnas.
            while (j < TOTAL_COLUMNAS) {

                // Calculo las posiciones.
                int x = offsetX + j * (ANCHO + separacion);
                int y = offsetY + i * (ALTO + separacion);

                // Creo un HashMap para cada cuadro.
                HashMap<String, Integer> cuadro = new HashMap<>();

                cuadro.put("x", x);
                cuadro.put("y", y);
                cuadro.put("ancho", ANCHO);
                cuadro.put("alto", ALTO);
                cuadro.put("radio", radio);
                cuadro.put("numero", numeros.get(contador));

                // Agrego el cuadro a la lista.
                quadList.add(cuadro);

                contador++;
                j++;
            }

            i++;
        }
    }

    public void dibujarCuadrados(Interfaz interfaz, int esperado,
            int mouseX, int mouseY) {

        int i = 0;

        while (i < quadList.size()) {

            HashMap<String, Integer> cuadro = quadList.get(i);

            // Recupero las caracteristicas del cuadro.
            int x = cuadro.get("x");
            int y = cuadro.get("y");
            int ancho = cuadro.get("ancho");
            int alto = cuadro.get("alto");
            int radio = cuadro.get("radio");
            int numero = cuadro.get("numero");

            // Compruebo si el numero ya fue acertado.
            boolean seleccionado = numero < esperado;

            // Compruebo si el cursor esta dentro.
            boolean hover = mouseX >= x && mouseX < x + ancho
                    && mouseY >= y && mouseY < y + alto;

            // Compruebo si el cuadro fue seleccionado incorrectamente.
            boolean error = cuadro.getOrDefault("error", 0) == 1;

            // Obtengo el color desde el modulo de interfaz.
            int colorCuadro = interfaz.obtenerColorCuadro(
                    seleccionado, hover, error);

            // Dibujo el cuadro en Processing.
            app.fill(colorCuadro);
            app.stroke(0);
            app.rect(x, y, ancho, alto, radio);

            i++;
        }
    }

    public void mostrarNumeros() {

        int i = 0;

        while (i < quadList.size()) {

            HashMap<String, Integer> cuadro = quadList.get(i);

            // Recupero las posiciones y el numero.
            int x = cuadro.get("x");
            int y = cuadro.get("y");
            int ancho = cuadro.get("ancho");
            int alto = cuadro.get("alto");
            int numero = cuadro.get("numero");

            // Configuro el texto.
            app.fill(0);
            app.textSize(20);
            app.textAlign(PApplet.CENTER, PApplet.CENTER);

            // Muestro el numero en el centro del cuadro.
            app.text(numero, x + ancho / 2f, y + alto / 2f);

            i++;
        }
    }

    // Reinicio la matriz para comenzar otra partida.
    public void reiniciarMatriz() {

        crearNumeros();

        mezclarNumeros();

        crearCuadrados();
    }

    // Regreso la lista de cuadros para que Logica pueda consultarla.
    public ArrayList<HashMap<String, Integer>> getCuadros() {

        return quadList;
    }

    // Marco el cuadro que fue seleccionado incorrectamente.
    public void marcarError(int numeroSeleccionado) {

        int i = 0;

        while (i < quadList.size()) {

            HashMap<String, Integer> cuadro = quadList.get(i);

            if (cuadro.get("numero") == numeroSeleccionado) {

                cuadro.put("error", 1);
            }

            i++;
        }
    }
}