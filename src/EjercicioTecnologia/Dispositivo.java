package EjercicioTecnologia;

public class Dispositivo {
    public String marca;
    public String modelo;

    public Dispositivo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
    }

    public void encender() {
        System.out.println("Encendiendo dispositivo " + marca + " " + modelo + "...");
    }

    public void mostrarInfo() {
        System.out.println("📱 Marca: " + marca + " | Modelo: " + modelo);
    }
}

