import animales.Animal;
import animales.Delfin;
import animales.Loro;
import java.util.Scanner;

public class Main {
    static void menu(){
        System.out.println("=========Menu=========");
        System.out.println("1. agregar animal");
        System.out.println("2. alimentar animal");
        System.out.println("3. ver animales");
        System.out.println("4. ver sonidos");
        System.out.println("5. ver habilidades");
        System.out.println("6. salir");
    }
    static void creaAnimal(String nombre, int edad) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nIngresa un número según el tipo de animal\n1. Leon\n2. Loro\n3. Delfin");

        int opcion = Integer.parseInt(sc.nextLine());
        switch (opcion) {
            case 1:
                System.out.println("Ingresa el nombre del animal");
                System.out.println("Ingresa la edad del animal");


                break;
            case 2:
                break;
            case 3:
                break;
            default:
                System.out.println("Opción inválida, intenta nuevamente"); creaAnimal(nombre, edad);
        }
    }


    public static void main(String[] args) {
        System.out.println("Bienvenido al Zoologico");
        Scanner sc = new Scanner(System.in);
        //menu();

        Zoologico zoologico = new Zoologico();

        Animal animal1 = new Delfin("Winter", 10);
        Animal animal2 = new Loro("Sebastian", 36);

        zoologico.agregaAnimal(animal1);
        zoologico.agregaAnimal(animal2);

        boolean salir = false;
        while(!salir){
            menu();
            int opcion = Integer.parseInt(sc.nextLine());
            switch(opcion){
                case 1:
                    System.out.println("Ingresa el nombre del animal");
                    String nombre = sc.nextLine();
                    System.out.println("Ingresa la edad del animal");
                    int edad = Integer.parseInt(sc.nextLine());

                    creaAnimal(nombre, edad);
                    break;
                case 2:
                    break;
                case 3:
                    break;
                case 4:
                    break;
                case 5:
                    break;
                case 6:
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }


    }
}