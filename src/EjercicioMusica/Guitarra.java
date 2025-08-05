package EjercicioMusica;

public class Guitarra extends InstrumentoMusical {
    public int numeroCuerdas;

    public Guitarra(String nombre, String tipo, int numeroCuerdas) {
        super(nombre, tipo);
        this.numeroCuerdas = numeroCuerdas;
    }


    public void tocar() {
        System.out.println(" Rasgueando la guitarra: " + nombre + " con " + numeroCuerdas + " cuerdas.");
    }

    public void afinar() {
        System.out.println(nombre + " está siendo afinada.");
    }
}
