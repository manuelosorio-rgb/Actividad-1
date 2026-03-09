import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[] arreglo1 = new int[7];
        int[] arreglo2 = new int[7];
        int[] arreglo3 = new int[7];

        double suma = 0;
        double promedio;

        System.out.println("Ingrese 7 numeros para el primer arreglo:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            arreglo1[i] = sc.nextInt();
        }

        System.out.println("\nIngrese 7 numeros para el segundo arreglo:");

        for (int i = 0; i < 7; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            arreglo2[i] = sc.nextInt();
        }

        for (int i = 0; i < 7; i++) {
            arreglo3[i] = arreglo1[i] - arreglo2[i];
            suma += arreglo3[i];
        }

        promedio = suma / 7;

        System.out.println("\nDatos del tercer arreglo:");

        for (int i = 0; i < 7; i++) {
            System.out.println("Posicion " + i + ": " + arreglo3[i]);
        }

        System.out.println("\nPromedio: " + promedio);

        sc.close();
    }
}