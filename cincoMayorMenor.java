import java.util.Scanner;

public class cincoMayorMenor {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int mayor, menor;

        System.out.print("Ingrese el número 1= ");
        int num = scan.nextInt();
        

        mayor = num;
        menor = num;

        for (int i = 2; i <= 5; i++) {
            System.out.print("Ingrese el número= " + i + ": ");
            num = scan.nextInt();

            if (num > mayor) {
                mayor = num;
            }
            if (num < menor) {
                menor = num;
            }
        }

        System.out.println("\nEl número mayor es= " + mayor);
        System.out.println("El número menor es= " + menor);

        scan.close();
    }
}