package EjercicioRealeza;

    public class MainRealeza {
        public static void main(String[] args) {
            // Polimorfismo: usamos tipo Rey para objetos distintos
            Rey r1 = new Rey("Clarence", 65);
            Rey r2 = new Principe("Luis", 20, "Norte del Reino");

            // Llamamos métodos sobrescritos
            r1.darOrden(); // Rey da orden general
            r2.darOrden(); // Principe da orden en su reino asignado

            // Mostrar información
            r1.mostrarInfo();
            r2.mostrarInfo();
        }
    }


