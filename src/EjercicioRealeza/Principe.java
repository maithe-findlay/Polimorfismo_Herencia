package EjercicioRealeza;
public class Principe extends Rey {
    private String reinoAsignado;

    // Constructor
    public Principe(String nombre, int edad, String reinoAsignado) {
        super(nombre, edad);
        this.reinoAsignado = reinoAsignado;
    }

    //sobreescribe el metodo heredado
    public void darOrden() {
        System.out.println(nombre + " (príncipe de " + reinoAsignado + ") da una orden en su territorio.");
    }

    // Método  del príncipe
    public void entrenar() {
        System.out.println(nombre + " está entrenando para ser rey algún día.");
    }
}
