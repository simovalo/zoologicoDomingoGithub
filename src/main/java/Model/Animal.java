package Model;

import java.util.ArrayList;
import java.util.UUID;

public abstract class Animal {
    private String nombre;
    private String id;

    public Animal(String nombre, String id) {
        this.nombre = nombre;
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public String getId() {
        return id;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setId(String id) {
        this.id = id;
    }

    public abstract void hacerSonido();

    public String comer(){
        System.out.println("Comiendo");
        return "comio";
    }
}
