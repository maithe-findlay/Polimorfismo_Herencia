package EjercicioAnimal;

public class MainAnimal {
    public static void main(String[] args) {

        // Usamos polimorfismo para declarar objetos
        Animal perro = new Perro("Tommy", "Labrador");
        Animal gato = new Gato("Luna", "Negro");
        Animal noEspecificado = new Animal("Criatura");

                // Se llaman métodos sobreescritos
                perro.hacerSonido(); // Max (raza Labrador) ladra: ¡Guau guau!
                gato.hacerSonido();  // Luna (color Negro) maúlla: ¡Miau!
                noEspecificado.hacerSonido(); // Criatura hace un sonido genérico.

                // Mostrar información común
                perro.mostrarInfo();
                gato.mostrarInfo();
                noEspecificado.mostrarInfo();
            }
        }



