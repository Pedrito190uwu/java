import java.util.Scanner;

public class Contrasena {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        String claveCorrecta = "sena2025";
        String claveIngresada = "";

        while (!claveIngresada.equals(claveCorrecta)) {
            System.out.print("Ingrese la contraseña: ");
            claveIngresada = scan.nextLine();

            if (!claveIngresada.equals(claveCorrecta)) {
                System.out.println("Contraseña equivocada. Intente nuevamente\n");
            }
        }

        System.out.println("se a permitido el acceso");
        scan.close();
    }
}