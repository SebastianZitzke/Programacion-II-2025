package dbz_game;

public class Luchador {

    //Atributos
    private String nombre;
    private int nivelVida;
    private int ki;

    //Constructor
    public Luchador(String nombre, int nivelVida, int ki) {
        this.nombre = nombre;
        this.nivelVida = nivelVida;
        this.ki = ki;
    }

    public String getNombre() {
        return nombre;
    }

    public int getNivelVida() {
        return nivelVida;
    }

    public int getKi() {
        return ki;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setNivelVida(int nivelVida) {
        this.nivelVida = nivelVida;
    }

    public void setKi(int ki) {
        this.ki = ki;
    }
}
