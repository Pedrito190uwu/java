import java.util.Scanner;

public class tresContarNumeros {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int pos = 0;
        int ne = 0;
        int cero = 0;

        System.out.println("ingesa 10 números:");

        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + "=");
            int num = scan.nextInt();

            if (num > 0) {
                pos++;
            } else if (num < 0) {
                ne++;
            } else {
                cero++;
            }
        }

        System.out.println("\nResultados:");
        System.out.println("Negativos: " + ne);
        System.out.println("Positivos: " + pos);
        System.out.println("Ceros: " + cero);

        scan.close();
    }
}