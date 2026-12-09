package s052_Singleton;

public class Main {
    public static void main(String[] args) {
        GestorPartidas gestorCombate = GestorPartidas.getInstancia();
        GestorPartidas gestorInventario = GestorPartidas.getInstancia();

        // Comprobamos que ambas variables apuntan exactamente al mismo objeto
        System.out.println("¿Misma instancia? " + (gestorCombate == gestorInventario));

        gestorCombate.setNombreJugador("Lyra");
        gestorCombate.setNivelActual(5);
        gestorInventario.subirNivel();

        // Los cambios hechos desde una referencia se reflejan en la otra
        gestorInventario.mostrarDatosPartida(); // Jugador: Lyra | Nivel actual: 6
    }
}