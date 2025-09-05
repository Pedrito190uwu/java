import java.util.Scanner;

public class diesCajero { 
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int saldo = 1000000;
        int opcion;

          do{  
            System.out.println("\n-CAJERO AUTOMÁTICO-");
            System.out.println("1. saber saldo");
            System.out.println("2. sacar dinero");
            System.out.println("3. ingresar dinero");
            System.out.println("4. Salir");
            System.out.print("Elija una opción: ");

             opcion = scan.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Su saldo actual es: $" + saldo);
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad a retirar: ");
                    int retiro = scan.nextInt();
                    if (retiro > saldo) {
                        System.out.println("Fondos insuficientes.");
                    } else {
                        saldo -= retiro;
                        System.out.println("sacar exitoso. Su nuevo saldo es: $" + saldo);
                    }
                    break;
                case 3:
                    System.out.print("Ingrese la cantidad a ingresar: ");
                    int deposito = scan.nextInt();
                    saldo += deposito;
                    System.out.println("ingresar exitoso. Su nuevo saldo es: $" + saldo);
                    break;
                case 4:
                    System.out.println("Gracias por usar el cajero");
                    break;

                default:
                System.out.println("error no invalida intente de nuevo");
            }
        }while (opcion != 4);
            
          scan.close();

            }
        }
            
        
    