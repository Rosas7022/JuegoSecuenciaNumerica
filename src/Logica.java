public class Logica {

    //el juego espera que pulses el numero esperado (1) si pulso (2) sera false, si pulso el correcto sera true y seguira el juego.
    public boolean validarNumero(int numeroSeleccionado, int numeroEsperado) {
        return numeroSeleccionado == numeroEsperado;
       
    
}   
    //el juego espera el numero 3, si se selecciona el 3 validarNumero devuelve true, y el juego avanza +1 si se selecciona uno no esperado no avanzaSecuencia.
    public int avanzarSecuencia(int numeroEsperado) {
        return numeroEsperado +1;
    }
    




    
}








