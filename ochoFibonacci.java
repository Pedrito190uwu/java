
import java.util.Scanner;

public class ochoFibonacci {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Ingrese un número: ");
        int n = scan.nextInt();

        int num1 = 0;
        int num2 = 1;
        int suma;

        System.out.println("Serie Fibonacci:");

        for (int i = 1; i <= n; i++) {
            System.out.print(num1 + " ");   
            suma = num1 + num2;            
            num1 = num2;                  
            num2 = suma;
        }

        scan.close();
    }
}