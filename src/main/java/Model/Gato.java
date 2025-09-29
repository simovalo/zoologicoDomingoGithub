package Model;

public class Gato extends Animal {
    private int numeroBigotes;

    public Gato(int numeroBigotes, String nombre,String id) {
        super(nombre, id);
        this.numeroBigotes = numeroBigotes;
    }
    public int getNumeroBigotes() {
        return numeroBigotes;
    }
    public void setNumeroBigotes(int numeroBigotes) {
        this.numeroBigotes = numeroBigotes;
    }
    @Override
    public String toString() {
        return super.toString() + ", numeroBigotes: " + numeroBigotes;
    }
    void miau() {
        System.out.println("Miau");
    }

    @Override
    public void hacerSonido() {
        System.out.println("miauu");
    }
}
