package animales;

public class Delfin extends Animal implements Acuatico{
    public Delfin() {
        super();
    }
    public Delfin(String nombre, int edad) {
        super(nombre, edad);
    }

    @Override
    public void hacerSonido(){
        System.out.println("Silvar 🐬");
    }

    @Override
    public void nadar() {
        System.out.println("Nado relajaooo");
    }
}
