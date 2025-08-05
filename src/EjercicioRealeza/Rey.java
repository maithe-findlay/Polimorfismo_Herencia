package EjercicioRealeza;

public class Rey {
    protected String nombre;
    protected int edad;

    // Constructor
    public Rey(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // Metodo general que será sobrescrito
    public void darOrden() {
        System.out.println(nombre + " da una orden real a todo el reino.");
    }

    // Metodo para mostrar información
    public void mostrarInfo() {
        System.out.println(" Rey: " + nombre + ", Edad: " + edad);
    }
}
