import processing.core.PApplet;

public class Cronometro {

    private PApplet app;
    private int inicio;
    private int transcurrido;
    private boolean activo;
    private int record = -1;

    // Constructor
    public Cronometro(PApplet app) {
        this.app = app;
    }

    // Iniciar el cronometro
    public void iniciarTiempo() {
        inicio = app.millis();
        transcurrido = 0;
        activo = true;
    }

    // Actualizar el tiempo
    public void actualizarTiempo() {
        if (activo) {
            transcurrido = app.millis() - inicio;
        }
    }

    // Detener el cronometro
    public void detenerTiempo() {
        actualizarTiempo();
        activo = false;
    }

    // Registrar el mejor tiempo
    public void registrarRecord() {
        if (record == -1 || transcurrido < record) {
            record = transcurrido;
        }
    }

    // Reiniciar el cronometro
    public void reiniciarTiempo() {
        inicio = 0;
        transcurrido = 0;
        activo = false;
    }
}