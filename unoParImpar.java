
import java.util.Scanner;

public class unoParImpar {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un nUmero entero positivo: ");
        int n = scan.nextInt();

        if (n > 0) {
            for (int i = 1; i <= n; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " es par");
                } else {
                    System.out.println(i + " es impar");
                }
            }
        } else {
            System.out.println("Numero no válido. Debe ser positivo.");
        }

        scan.close();
    }
}