package animales;

public class Loro extends Animal implements Volador{
    public Loro() {
        super();
    }
    public Loro(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido(){
        System.out.println("Parlotear 🦜");
    }

    @Override
    public void volar() {
        System.out.println("Aqui volando chill 🤙");
    }
}
