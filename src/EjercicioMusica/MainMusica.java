package EjercicioMusica;

public class MainMusica{
    public static void main(String[] args) {

        InstrumentoMusical inst1 = new InstrumentoMusical("Tambor", "Percusión");
        InstrumentoMusical inst2 = new Guitarra("Gibson", "Cuerda", 6);

        // Llamamos a métodos
        inst1.tocar(); // Instrumento genérico
        inst2.tocar(); // Método sobrescrito en Guitarra

        // Mostrar información
        inst1.mostrarInfo();
        inst2.mostrarInfo();
    }
}
