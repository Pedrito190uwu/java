import java.util.Scanner;
import java.util.Random;

public class sieteAdivinarNumero {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Random rand = new Random();

        int misterio = rand.nextInt(50) + 1;
        int oportunidad;

        System.out.println(" pedrito adivina el número entre 1 a 50");

        do {
            System.out.print("pedrito ingresa un número: ");
            oportunidad = scan.nextInt();

            if (oportunidad > misterio) {

                System.out.println("El número misterioso es menor.");

            } else if (oportunidad < misterio) {

                System.out.println("El número misterioso es mayor.");

            } else {
                System.out.println("muy bien pedrito número misterioso era " + misterio);
                
            }
        } while (oportunidad != misterio);

        scan.close();
    }
}