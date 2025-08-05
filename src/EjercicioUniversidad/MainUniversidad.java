package EjercicioUniversidad;

public class MainUniversidad {
    public static void main(String[] args) {
        // Polimorfismo: objetos declarados como tipo Persona
        Persona p1 = new Persona("Luis", 35);
        Persona p2 = new Estudiante("Maithe", 18, "Ingeniería de Software");

        // Metodo sobreescrito
        p1.presentarse(); // Persona normal
        p2.presentarse(); // Estudiante personalizado

        // Información común
        p1.mostrarInfo();
        p2.mostrarInfo();
    }
}
