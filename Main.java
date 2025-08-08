package Ejercicio_CajerAutomatico;

import Ejercicio_CajerAutomatico.Packcage.ATM;
import Ejercicio_CajerAutomatico.Packcage.Users;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Crear una instancia de ATM con un saldo inicial
        ATM initialBalance = new ATM(10000000.0);

        // Mapa de nombre de Usuario -> objeto Users
        Map<String, Users> usuarios = new HashMap<>();

        // Agregar usuarios
        usuarios.put("YesidL12", new Users("YesidL12", "1234", 1000.0));
        usuarios.put("MariaG", new Users("MariaG", "5678", 500.0));

        // Acceder a datos del usuario
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese su nombre de usuario: ");
        Users usuarioIngresado = usuarios.get(scanner.nextLine());

        if(usuarioIngresado != null){

            System.out.print("Ingrese su contraseña: ");
            String passwordIngresada = scanner.nextLine();

            int intentos = 3;
            while(intentos > 1 && !usuarioIngresado.getPassword().equals(passwordIngresada)){
                System.out.println("Contraseña incorrecta. Le quedan " + (intentos -1) + " intentos.");
                passwordIngresada = scanner.nextLine();
                intentos--;
            }

            if(usuarioIngresado.getPassword().equals(passwordIngresada)){

                System.out.print("Bienvenido " + usuarioIngresado.getNombreUsuario() + "!");

                boolean salir = false;

                while (!salir) {

                    System.out.println("Seleccione una opción: ");
                    System.out.println("1. Consultar saldo");
                    System.out.println("2. Retirar dinero");
                    System.out.println("3. Depositar dinero");
                    System.out.println("4. Salir");

                    int opcion = scanner.nextInt();

                    switch (opcion){
                        case 1:
                            System.out.println("Su saldo es: " + usuarioIngresado.getSaldo());
                            break;

                        case 2:
                            System.out.println("Ingrese la cantidad a retirar: ");
                            double cantidadRetiro = scanner.nextDouble();
                            if (cantidadRetiro > 0 && cantidadRetiro <= usuarioIngresado.getSaldo() && initialBalance.withdraw(cantidadRetiro)){
                                usuarioIngresado.setSaldo(usuarioIngresado.getSaldo() - cantidadRetiro);
                                System.out.println("Retiro exitoso. Su nuevo saldo es: " + usuarioIngresado.getSaldo());
                            } else if ( cantidadRetiro > usuarioIngresado.getSaldo()) {
                                System.out.println("Fondos insuficientes. Su saldo actual es: " + usuarioIngresado.getSaldo());
                            } else {
                                System.out.println("Cantidad no válida.");
                            }
                            break;

                        case 3:
                            System.out.println("Ingrese la cantidad a depositar: ");
                            double cantidadDeposito = scanner.nextDouble();
                            if (cantidadDeposito > 0) {
                                usuarioIngresado.setSaldo(usuarioIngresado.getSaldo() + cantidadDeposito);
                                initialBalance.deposit(cantidadDeposito);
                                System.out.println("Depósito exitoso. Su nuevo saldo es: " + usuarioIngresado.getSaldo());
                            }
                            break;

                        case 4:
                            salir = true;
                            break;

                        default:
                            System.out.println("Opción no válida. Por favor, intente de nuevo.");
                            continue;
                    }
                }
            }
            else {
                System.out.println("Contraseña incorrecta.");
            }
        }
        else {
            System.out.println("Usuario no encontrado.");
        }

    }
}
