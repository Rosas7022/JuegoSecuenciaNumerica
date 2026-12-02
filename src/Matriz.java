import processing.core.PApplet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;

public class Matriz {

    int TOTAL_FILAS = 4;
    int TOTAL_COLUMNAS = 4;

    int totalCuadros = TOTAL_FILAS * TOTAL_COLUMNAS;

    ArrayList<Integer> numeros = new ArrayList<>();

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
}