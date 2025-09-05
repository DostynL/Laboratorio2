import java.util.Scanner;

public class Main {

    private Scanner scanner;

    public Main() {
        scanner = new Scanner(System.in);
    }

    public static void main(String[] args) {
        Main main = new Main();
        main.iniciarJuego();
    }

    private void iniciarJuego() {
        System.out.println("MEMORIA");

        System.out.print("Jugador 1 ingrese su nombre: ");
        String nombre1 = scanner.nextLine();
        Jugador jugador1 = new Jugador(nombre1);

        System.out.print("Jugador 2 ingrese su nombre: ");
        String nombre2 = scanner.nextLine();
        Jugador jugador2 = new Jugador(nombre2);

        boolean continuar = true;

        while (continuar) {
            Juego juego = new Juego(jugador1, jugador2, 4, 4);

            while (!juego.verificarFinJuego()) {
                juego.mostrarGanador();
                System.out.println(juego.getTurnoActual().getNombre() + ", es tu turno.");

                int fila1 = pedirCoordenada("Ingrese la fila de la primera ficha: ");
                int col1 = pedirCoordenada("Ingrese la columna de la primera ficha: ");
                int fila2 = pedirCoordenada("Ingrese la fila de la segunda ficha: ");
                int col2 = pedirCoordenada("Ingrese la columna de la segunda ficha: ");

                juego.jugarTurno(fila1, col1, fila2, col2);
            }

            System.out.println("Fin del juego.");
            juego.mostrarGanador();

            System.out.print("Desean iniciar otra partida? (S/N): ");
            String respuesta = scanner.nextLine();
            if (!respuesta.equalsIgnoreCase("S")) {
                continuar = false;
            }
        }

        System.out.println("Gracias por jugar, vuelva luego.");
    }

    private int pedirCoordenada(String mensaje) {
        int valor = -1;
        boolean valido = false;

        while (!valido) {
            System.out.print(mensaje);
            try {
                valor = Integer.parseInt(scanner.nextLine());
                if (valor >= 0) {
                    valido = true;
                } else {
                    System.out.println("Ingrese un numero valido, puede ser 0 o mayor.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero entero.");
            }
        }

        return valor;
    }
}
