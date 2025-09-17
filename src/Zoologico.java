import animales.*;

import java.util.ArrayList;

public class Zoologico {
    ArrayList<Animal> animales = new ArrayList<Animal>();

    public void agregaAnimal(Animal a) {
        this.animales.add(a);
    }

    public ArrayList<Animal> getAnimales() {
        return animales;
    }

    public void mostrarSonidos(ArrayList<Animal> animales) {
        for (Animal a : animales) {
            a.hacerSonido();
        }
    }

    public void mostrarHabilidad(ArrayList<Animal> animales) {
        for (Animal a : animales) {
            if(a instanceof Delfin)
                System.out.println("Nado lo más de bueno");
            else if (a instanceof Loro)
                System.out.println("Vuelo alto alto, y además imito tu voz");
        }
    }
}
