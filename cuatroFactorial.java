import java.util.Scanner;

public class cuatroFactorial {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int n = scan.nextInt();

        long factorial = 1;

        if (n >= 0) {
            for (int i = 1; i <= n; i++) {
                factorial *= i;
            }
            System.out.println("factorial de " + n + " = " + factorial);
        } else {
            System.out.println("no hay el factorial de un numero negativo");
        }

        scan.close();
    }
}