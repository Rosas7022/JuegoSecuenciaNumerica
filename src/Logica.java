import java.util.HashMap;
import java.util.List;

public class Logica {

    //el juego espera que pulses el numero esperado (1) si pulso (2) sera false, si pulso el correcto sera true y seguira el juego.
    public boolean validarNumero(int numeroSeleccionado, int numeroEsperado) {
        return numeroSeleccionado == numeroEsperado;
       
    
}   
    //el juego espera el numero 3, si se selecciona el 3 validarNumero devuelve true, y el juego avanza +1 si se selecciona uno no esperado no avanzaSecuencia.
    public int avanzarSecuencia(int numeroEsperado) {
        return numeroEsperado +1;
    }

    //cuando el jugador seleccione el numero 16, avanzarSecuencia devuelve 17, y verificarVictoria devuelve true. si aun no ha pulsado todos no se usa verificarVictoria.
    public boolean verificarVictoria(int numeroEsperado, int total) {
        return numeroEsperado > total;
    }
    
    //cuando el jugador seleccione todos los cuadros, reiniciarLogica lo devuelve a 1 para volver a empezar.
    public int reiniciarLogica() {
        return 1;
    }

    /* detecta en que cuadro se ha echo click, el for recorre los cuadros con una lista de HashMap, el if revisa si el click esta dentro de los cuadros,
      si si devuelve el numero de cada cuadro. si el click es fuera del tablero devuelve -1*/
    public int detectarClick(int mouseX, int mouseY, List<HashMap<String, Integer>> cuadros) {

        for (HashMap<String, Integer> cuadro : cuadros) {
            int x = cuadro.get("x"); //POSICION X DEL CUADRO
            int y = cuadro.get("y"); //POSICION Y DEL CUADRO
            int ancho = cuadro.get("ancho");
            int alto = cuadro.get("alto");

            if (mouseX >= x && mouseX < x + ancho && mouseY >= y && mouseY < y + alto) { // && = Y   
                return cuadro.get("numero"); 
            }

        }
        return -1;

    }
}



    









