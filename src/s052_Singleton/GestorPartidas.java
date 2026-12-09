package s052_Singleton;

public class GestorPartidas {

    // Instancia única privada y estática (thread-safe mediante inicialización eager)
    private static final GestorPartidas INSTANCIA = new GestorPartidas();

    private String nombreJugador;
    private int nivelActual;

    // Constructor privado para evitar instanciación externa con `new`
    private GestorPartidas() {
        this.nombreJugador = "Aventurero";
        this.nivelActual = 1;
    }

    // Punto de acceso global a la única instancia
    public static GestorPartidas getInstancia() {
        return INSTANCIA;
    }

    // Configurar o consultar el nombre del jugador
    public String getNombreJugador() {
        return nombreJugador;
    }

    public void setNombreJugador(String nombreJugador) {
        if (nombreJugador != null && !nombreJugador.isBlank()) {
            this.nombreJugador = nombreJugador.trim();
        }
    }

    // Consultar o modificar el nivel actual
    public int getNivelActual() {
        return nivelActual;
    }

    public void setNivelActual(int nivelActual) {
        if (nivelActual >= 1) {
            this.nivelActual = nivelActual;
        }
    }

    public void subirNivel() {
        this.nivelActual++;
    }

    // Consultar un resumen completo de la partida actual
    public String obtenerResumenPartida() {
        return String.format("Jugador: %s | Nivel actual: %d", nombreJugador, nivelActual);
    }

    public void mostrarDatosPartida() {
        System.out.println(obtenerResumenPartida());
    }
}
