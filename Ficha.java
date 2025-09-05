public class Ficha {

    private String simbolo;
    private boolean descubierta;
    private boolean emparejada;

    public Ficha(String simbolo) {
        this.simbolo = simbolo;
        this.descubierta = false;
        this.emparejada = false;
    }

    public String getSimbolo() {
        return simbolo;
    }

    public boolean estaDescubierta() {
        return descubierta;
    }

    public boolean estaEmparejada() {
        return emparejada;
    }

    public void setDescubierta(boolean valor) {
        this.descubierta = valor;
    }

    public void setEmparejada(boolean valor) {
        this.emparejada = valor;
    }
}
