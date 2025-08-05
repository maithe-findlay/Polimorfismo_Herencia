package EjercicioTecnologia;

public class Celular extends Dispositivo {
    public String numeroSim;

    public Celular(String marca, String modelo, String numeroSim) {
        super(marca, modelo); // llamamos al constructor de Dispositivo
        this.numeroSim = numeroSim;
    }

    public void encender() {
        System.out.println("Encendiendo celular " + marca + " " + modelo + " con SIM: " + numeroSim);
    }

    public void llamar(String destino) {
        System.out.println("Llamando a " + destino + " desde " + numeroSim + "...");
    }
}
