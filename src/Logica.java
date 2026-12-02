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





    
}








