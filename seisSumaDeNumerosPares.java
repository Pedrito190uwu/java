import java.util.Scanner;

public class seisSumaDeNumerosPares {
      public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int suma = 0;

        System.out.println("ingesa numeros enteros positivos:");
        int n = scan.nextInt();


            if (n > 0) {
            
                for (int i = 2; i <= n; i+=2) {
                    
                    suma+=i;
                
                }
                System.out.println("suma de los numeros pares desde 1 hasta " + n + " = " + suma);
            } else {
                 System.out.println("INGESE UN NUMERO POSITIVO >:(");
            }

        scan.close();
    }
}
