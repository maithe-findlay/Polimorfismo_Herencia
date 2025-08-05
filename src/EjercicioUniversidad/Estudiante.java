package EjercicioUniversidad;

public class Estudiante extends Persona {
    public String carrera;

    public Estudiante(String nombre, int edad, String carrera) {
        super(nombre, edad); // Llama al constructor de Persona
        this.carrera = carrera;
    }


    public void presentarse() {
        System.out.println("Hola, soy " + nombre + ", tengo " + edad + " años y estudio " + carrera + ".");
    }

    public void estudiar() {
        System.out.println(nombre + " está estudiando " + carrera + " intensamente.");
    }
}
