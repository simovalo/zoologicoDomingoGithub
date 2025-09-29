package Model;
import java.util.ArrayList;
import java.util.Optional;

public class Zoologico {
    private String nombre;
    private ArrayList<Animal> listaAnimales;

    public Zoologico( String nombre) {
        this.nombre = nombre;
        this.listaAnimales = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public ArrayList<Animal> getAnimales() {
        return listaAnimales;
    }

    public void setAnimales(ArrayList<Animal> animales) {
        this.listaAnimales = animales;
    }
    public String toString() {
        return "Zoologico{" +
                "nombre='" + nombre + '\'' +
                ", animales=" + listaAnimales +
                '}';
    }

    public String registrarAnimal1(Animal animal) {
        Optional<Animal> existente = buscarAnimal(animal.getId());
        if (existente.isPresent()) {
            return "El animal ya existe";
        }else {
            listaAnimales.add(animal);
            return "Animal registrado correctamente";
        }
    }

    public Optional<Animal> buscarAnimal(String id) {
        return listaAnimales.stream().filter(animal -> animal.getId().equals(id)).findFirst();
    }

    public ArrayList<Gato> obtenerGatos() {
        ArrayList<Gato> gatos = new ArrayList<>();
        for (Animal animal : listaAnimales) {
            if (animal instanceof Gato) {
                gatos.add((Gato) animal);
            }
        }
        return gatos;
    }
}
