    package Model;

    public class Perro extends Animal {
        private String color;

        public Perro(String color, String nombre, String id) {
            super(nombre, id);
            this.color = color;
        }
        public String getColor() {
            return color;
        }
        public void setColor(String color) {
            this.color = color;
        }

        @Override
        public String toString() {
            return super.toString() + ", color: " + color;
        }
        @Override
        public void hacerSonido (){
            System.out.println("Guau");
        }

        @Override
        public String comer() {
            System.out.println("Comiendo cuido");
            return "comio cuido";
        }
    }
