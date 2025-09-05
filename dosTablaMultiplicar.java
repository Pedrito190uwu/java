import java.util.Scanner;

public class dosTablaMultiplicar {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("registre un número: ");
        int n = scan.nextInt();

        System.out.println("tabla de multiplicar = " + n + ":");

        for (int i = 1; i <= 10; i++) {
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        scan.close();
    }
}