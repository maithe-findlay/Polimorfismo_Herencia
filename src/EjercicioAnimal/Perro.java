package EjercicioAnimal;
public class Perro extends Animal {
    public String raza;

    public Perro(String nombre, String raza) {
        super(nombre); // Llama al constructor de la clase padre
        this.raza = raza;
    }

    // Sobrescribimos el metodo hacer sonido

    public void hacerSonido() {
        System.out.println( nombre + " (raza " + raza + ") ladra: ¡Guau guau!");
    }

    // Metodo propio de la clase perro
    public void correr() {
        System.out.println( nombre + " está corriendo.");
    }
}
