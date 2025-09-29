package App;

import Model.*;

public class Aplicacion {
    public static void main(String[] args) {
        Zoologico zoo = new Zoologico("Mi Zoológico");


        Perro perro1 = new Perro("Amarillo", "Corey", "0001");
        Gato gato1 = new Gato(7, "Copito", "0002");
        Vaca vaca1 = new Vaca(5, "Papel", "0003");
        Perro perro2 = new Perro("Negro", "Python", "0004");
        Vaca vaca2 = new Vaca(3, "Mayonesa", "0005");


        System.out.println(zoo.registrarAnimal1(perro1));
        System.out.println(zoo.registrarAnimal1(gato1));
        System.out.println(zoo.registrarAnimal1(vaca1));
        System.out.println(zoo.registrarAnimal1(perro2));
        System.out.println(zoo.registrarAnimal1(vaca2));


        System.out.println(zoo.registrarAnimal1(perro1));


        System.out.println("\n--- Animales en el zoológico ---");
        System.out.println(zoo);


        System.out.println("\n--- Buscar animal con ID '0003' ---");
        zoo.buscarAnimal("0003").ifPresentOrElse(
                animal -> System.out.println("Encontrado: " + animal.getNombre()),
                () -> System.out.println("No se encontró el animal")
        );


        System.out.println("\n--- Gatos en el zoológico ---");
        for (Gato g : zoo.obtenerGatos()) {
            System.out.println("Gato: " + g.getNombre() + " con " + g.getNumeroBigotes() + " bigotes");
        }


        System.out.println("\n--- Acciones de los animales ---");
        for (Animal animal : zoo.getAnimales()) {
            System.out.print(animal.getNombre() + ": ");
            animal.hacerSonido();
            animal.comer();
        }
    }
}

