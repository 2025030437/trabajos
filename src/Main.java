import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("¿Cuántas personas desea registrar? ");
        int n = sc.nextInt();
        sc.nextLine();

        Personas[] personas = new Personas[n];

        int hombres = 0, mujeres = 0;
        int menores = 0, adultos = 0;
        int i = 0;

        while (i < n) {

            System.out.println("\nPersona " + (i + 1));

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Edad: ");
            int edad = sc.nextInt();
            sc.nextLine();

            System.out.print("Género (Hombre/Mujer): ");
            String genero = sc.nextLine();

            personas[i] = new Personas(nombre, edad, genero);
            hombres += genero.equalsIgnoreCase("Hombre") ? 1 : 0;
            mujeres += genero.equalsIgnoreCase("Mujer") ? 1 : 0;
            adultos += edad >= 18 ? 1 : 0;
            menores += edad < 18 ? 1 : 0;

            i++;
        }

        i = 0;

        while (i < personas.length) {
            System.out.println(personas[i]);
            i++;
        }

        System.out.println("Hombres: " + hombres);
        System.out.println("Mujeres: " + mujeres);
        System.out.println("Menores de edad: " + menores);
        System.out.println("Adultos: " + adultos);

        sc.close();
    }
}

