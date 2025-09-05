import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;

public class Tablero {

    private int filas;
    private int columnas;
    private Ficha[][] fichas;

    private final String RESET = "\u001B[0m";
    private final String ROJO = "\u001B[31m";
    private final String VERDE = "\u001B[32m";
    private final String AMARILLO = "\u001B[33m";
    private final String AZUL = "\u001B[34m";
    private final String PURPLE = "\u001B[35m";
    private final String CYAN = "\u001B[36m";
    private final String BLANCO = "\u001B[37m";

    private HashMap<String, String> colorSimbolo;

    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.fichas = new Ficha[filas][columnas];

        colorSimbolo = new HashMap<>();
        colorSimbolo.put("A", ROJO);
        colorSimbolo.put("B", VERDE);
        colorSimbolo.put("C", AMARILLO);
        colorSimbolo.put("D", AZUL);
        colorSimbolo.put("E", PURPLE);
        colorSimbolo.put("F", CYAN);
        colorSimbolo.put("G", BLANCO);
        colorSimbolo.put("H", ROJO);
    }

    public int getFilas() {
        return filas;
    }

    public int getColumnas() {
        return columnas;
    }

    public Ficha getFicha(int fila, int columna) {
        return fichas[fila][columna];
    }

    public void inicializarFichas() {
        ArrayList<String> simbolos = new ArrayList<>();
        int totalFichas = filas * columnas;
        String[] baseSimbolos = {"A", "B", "C", "D", "E", "F", "G", "H"};

        for (int i = 0; i < totalFichas / 2; i++) {
            simbolos.add(baseSimbolos[i % baseSimbolos.length]);
            simbolos.add(baseSimbolos[i % baseSimbolos.length]);
        }

        Collections.shuffle(simbolos);

        int index = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                fichas[i][j] = new Ficha(simbolos.get(index));
                index++;
            }
        }
    }

    public void mostrarTablero() {
        System.out.println("Tablero:");
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                Ficha ficha = fichas[i][j];
                if (ficha.estaEmparejada() || ficha.estaDescubierta()) {
                    String color = colorSimbolo.getOrDefault(ficha.getSimbolo(), RESET);
                    System.out.print(" " + color + ficha.getSimbolo() + RESET + " ");
                } else {
                    System.out.print(" ? ");
                }
            }
            System.out.println();
        }
    }
}
