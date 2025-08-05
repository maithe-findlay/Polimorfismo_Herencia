
package EjercicioAnimal;

public class Animal {
    public String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    // aca agregare los metodos que pueden ser sobrescritos por los hijos

    public void hacerSonido() {
        System.out.println(nombre + " hace un sonido cualquiera (sin asignar).");
    }

    // metodo para mostrar info basica
    public void mostrarInfo() {
        System.out.println("Nombre: " + nombre);
    }
}
