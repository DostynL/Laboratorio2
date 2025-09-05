import java.util.ArrayList;
import java.util.Collections;

public class Juego {
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador turnoActual;
    private Tablero tablero;
    private boolean juegoActivo;

    public Juego(Jugador j1, Jugador j2, int filas, int columnas) {
        this.jugador1 = j1;
        this.jugador2 = j2;
        this.turnoActual = j1;
        this.tablero = new Tablero(filas, columnas);
        this.tablero.inicializarFichas();
        this.juegoActivo = true;
    }

    public Jugador getTurnoActual() {
        return turnoActual;
    }

    public void jugarTurno(int f1, int c1, int f2, int c2) {
        Ficha ficha1 = tablero.getFicha(f1, c1);
        Ficha ficha2 = tablero.getFicha(f2, c2);

        if (ficha1 == ficha2) {
            System.out.println("No se puede seleccionar la misma ficha dos veces.");
            return;
        }
        if (ficha1.estaEmparejada() || ficha2.estaEmparejada()) {
            System.out.println("Una de las fichas ya fue emparejada.");
            return;
        }

        ficha1.setDescubierta(true);
        ficha2.setDescubierta(true);

        tablero.mostrarTablero();

        if (ficha1.getSimbolo().equals(ficha2.getSimbolo())) {
            System.out.println("Par encontrado!");
            turnoActual.aumentarPuntaje();
            ficha1.setEmparejada(true);
            ficha2.setEmparejada(true);
        } else {
            System.out.println("No coinciden.");
            ficha1.setDescubierta(false);
            ficha2.setDescubierta(false);
            cambiarTurno();
        }
    }

    private void cambiarTurno() {
        if (turnoActual == jugador1) {
            turnoActual = jugador2;
        } else {
            turnoActual = jugador1;
        }
    }

    public boolean verificarFinJuego() {
        for (int i = 0; i < tablero.getFilas(); i++) {
            for (int j = 0; j < tablero.getColumnas(); j++) {
                if (!tablero.getFicha(i, j).estaEmparejada()) {
                    return false;
                }
            }
        }
        juegoActivo = false;
        return true;
    }

    public void mostrarGanador() {
        System.out.println("Marcador:");
        System.out.println(jugador1.getNombre() + ": " + jugador1.getPuntaje());
        System.out.println(jugador2.getNombre() + ": " + jugador2.getPuntaje());

        if (!juegoActivo) {
            if (jugador1.getPuntaje() > jugador2.getPuntaje()) {
                System.out.println("Ganó " + jugador1.getNombre() + "!");
            } else if (jugador2.getPuntaje() > jugador1.getPuntaje()) {
                System.out.println("Ganó " + jugador2.getNombre() + "!");
            } else {
                System.out.println("Es un empate.");
            }
        }
    }
}
