package Model;

public class Vaca extends Animal {
    private int numeroManchas;

    public Vaca(int numeroManchas, String nombre, String id) {
        super(nombre,id);
        this.numeroManchas = numeroManchas;
    }
    public int getNumeroManchas() {
        return numeroManchas;
    }
    public void setNumeroManchas(int numeroManchas) {
        this.numeroManchas = numeroManchas;
    }
    @Override
    public String toString() {
        return super.toString() + ", numeroManchas: " + numeroManchas;
    }
    void muu(){
        System.out.println("Muuu");
    }

    @Override
    public void hacerSonido() {

    }
}
