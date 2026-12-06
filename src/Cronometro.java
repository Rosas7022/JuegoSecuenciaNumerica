
import processing.core.PApplet;

public class Cronometro {

    private int inicio;
    private int transcurrido;
    private boolean activo;
    private int record = -1;

    // Iniciar el cronometro
    public void iniciarTiempo(int tiempoActual) {
        inicio = tiempoActual;
        transcurrido = 0;
        activo = true;
    }

    // Actualizar el tiempo
    public int actualizarTiempo(int tiempoActual) {
        if (activo) {
            transcurrido = tiempoActual - inicio;
        }

        return transcurrido;
    }

    // Detener el cronometro
    public void detenerTiempo(int tiempoActual) {
        actualizarTiempo(tiempoActual);
        activo = false;
    }

    // Registrar el mejor tiempo
    public int registrarRecord() {
        if (record == -1 || transcurrido < record) {
            record = transcurrido;
        }

        return record;
    }

    // Reiniciar el cronometro
    public void reiniciarTiempo() {
        transcurrido = 0;
        activo = false;
    }
}
