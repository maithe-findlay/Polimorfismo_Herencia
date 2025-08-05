package EjercicioAnimal;
public class Gato extends Animal {
        public String color;

        public Gato(String nombre, String color) {
            super(nombre);
            this.color = color;
        }

        // Sobrescribimos

        public void hacerSonido() {
            System.out.println(nombre + " (color " + color + ") maúlla: ¡Miau!");
        }

        // Metodo propio de la clase Gato
        public void dormir() {
            System.out.println(nombre + " está durmiendo.");
        }
    }
