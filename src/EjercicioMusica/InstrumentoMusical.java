package EjercicioMusica;

public class InstrumentoMusical {
    public String nombre;
    public String tipo;

    public InstrumentoMusical(String nombre, String tipo) {
        this.nombre = nombre;
        this.tipo = tipo;
    }

    public void tocar() {
        System.out.println("Tocando el instrumento musical: " + nombre + " (" + tipo + ").");
    }

    public void mostrarInfo() {
        System.out.println("Instrumento: " + nombre + " | Tipo: " + tipo);
    }
}

