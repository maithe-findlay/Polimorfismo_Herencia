package EjercicioTecnologia;

public class MainTecnologia {
    public static void main(String[] args) {

        // Polimorfismo: referencia tipo padre, objeto tipo hijo
        Dispositivo d1 = new Dispositivo("Iphone", "SE 2020");
        Dispositivo d2 = new Celular("Samsung", "Galaxy S21", "310-555-1234");

        // Método sobreescrito
        d1.encender(); // Dispositivo genérico
        d2.encender(); // Celular con SIM

        // Mostrar información general
        d1.mostrarInfo();
        d2.mostrarInfo();
    }
}