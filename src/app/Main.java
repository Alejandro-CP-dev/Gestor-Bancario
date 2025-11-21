package app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        CuentaBancaria cuenta1 = new CuentaBancaria("Camilo", "Lopez", "123456789101112", "Ahorros");
        CuentaBancaria cuenta2 = new CuentaBancaria("Jhon", "Cardenas", "10987654321", "Corriente");

        int opcion;
        do {

            System.out.println("\n===== MENÚ =====");
            System.out.println("1. Información de la cuenta");
            System.out.println("2. Consultar saldo");
            System.out.println("3. Consignar dinero");
            System.out.println("4. Retirar dinero");
            System.out.println("5. Comparar saldos entre cuentas");
            System.out.println("6. Transferir dinero entre cuentas");
            System.out.println("7. Salir");
            System.out.print("Seleccione una opción: ");


            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Elija la cuenta la cual le busca la informacion (1-2): ");
                    int opcionCuenta = sc.nextInt();
                    switch (opcionCuenta) {
                        case 1:
                            System.out.println(cuenta1.toString());
                            break;
                        case 2:
                            System.out.println(cuenta2.toString());
                            break;
                    }
                    break;
                case 2:
                    System.out.println("Elija la cuenta a la cual quiere consultarle el saldo: ");
                    int opcionSaldo = sc.nextInt();
                    switch (opcionSaldo) {
                        case 1:
                            System.out.println("Saldo de la cuenta: $" + cuenta1.consultarSaldo());
                            break;
                        case 2:
                            System.out.println("Saldo de la cuenta: $" + cuenta2.consultarSaldo());
                            break;
                    }
                    break;
                case 3:
                    System.out.println("Elija la cuenta a la cual quiere consignar el saldo: ");
                    int opcionConsignar = sc.nextInt();
                    switch (opcionConsignar) {
                        case 1:
                            System.out.println("Digite la cantidad a consignar: ");
                            double cantidad = sc.nextDouble();
                            cuenta1.consigar(cantidad);
                            break;
                        case 2:
                            System.out.println("Digite la cantidad a consignar: ");
                            double cantidad2 = sc.nextDouble();
                            cuenta2.consigar(cantidad2);
                            break;
                    }
                    break;
                case 4:
                    System.out.println("Elija la cuenta a la cual quiere retirar el saldo: ");
                    int opcionRetirar = sc.nextInt();
                    switch (opcionRetirar) {
                        case 1:
                            System.out.println("Digite la cantidad a retirar: ");
                            double cantidadR = sc.nextDouble();
                            cuenta1.retirar(cantidadR);
                            break;
                        case 2:
                            System.out.println("Digite la cantidad a retirar: ");
                            double cantidadR2 = sc.nextDouble();
                            cuenta2.retirar(cantidadR2);
                            break;
                    }
                    break;
                case 5:
                    System.out.println("Comparando saldos entre cuentas: ");
                    System.out.println(cuenta1.compararSaldos(cuenta2));
                    break;
                case 6:
                    System.out.println("Elija la cuenta de origen (1-2): ");
                    int origen = sc.nextInt();
                    System.out.println("Elija la cuenta de destino (1-2): ");
                    int destino = sc.nextInt();

                    if (origen == destino) {
                        System.out.println("Error: no se puede trasnferir a la misma cuenta");
                        break;
                    }

                    System.out.println("Digite la cantidad a trasnferir: ");
                    double montoTrans = sc.nextDouble();

                    if (origen == 1 && destino == 2) {
                        cuenta1.transferir(cuenta2, montoTrans);
                    } else if (origen == 2 && destino == 1) {
                        cuenta2.transferir(cuenta1, montoTrans);
                    } else {
                        System.out.println("Opcion no Valida");
                    }
                    break;
                case 7:
                    System.out.println("Hasta la proxima");
                    break;
                default:
                    System.out.println("Elija bien por favor");
                    break;
            }
        } while (opcion != 7);
        sc.close();
    }
}
