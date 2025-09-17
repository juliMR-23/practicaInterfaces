package animales;

public class Leon extends Animal{
    public Leon() {
        super();
    }
    public Leon(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido(){
        System.out.println("Rugir 🦁");
    }
}
