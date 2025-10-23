package HerenciaCuentas;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;


public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Ingrese el número de cuenta: ");
        String numeroCuenta = br.readLine();

        double saldoInicial = 0;
        while (true) {
            try {
                System.out.print("Ingrese el saldo inicial ($): ");
                saldoInicial = Double.parseDouble(br.readLine());
                if (saldoInicial < 0) {
                    System.out.println("El saldo no puede ser negativo.");
                } else {
                    break;
                }
            } catch (NumberFormatException e) {
                System.out.println("Debe ingresar un número válido.");
            }
        }

        CuentaAhorros cuenta = new CuentaAhorros(numeroCuenta, saldoInicial);

        int opcion = 0;
        do {
            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(br.readLine());
            } catch (NumberFormatException e) {
                System.out.println("Ingrese una opción numérica válida.");
                continue;
            }

            switch (opcion) {
                case 1:
                    System.out.println("Su saldo actual es: $" + cuenta.getSaldo());
                    break;
                case 2:
                    try {
                        System.out.print("Ingrese el monto a depositar: ");
                        double deposito = Double.parseDouble(br.readLine());
                        if (deposito <= 0) {
                            System.out.println("El monto debe ser positivo.");
                        } else {
                            cuenta.depositar(deposito);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Debe ingresar un número válido.");
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Ingrese el monto a retirar: ");
                        double retiro = Double.parseDouble(br.readLine());
                        if (retiro <= 0) {
                            System.out.println("El monto debe ser positivo.");
                        } else {
                            cuenta.retirar(retiro);
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Debe ingresar un número válido.");
                    }
                    break;
                case 4:
                    System.out.println("Gracias por usar el sistema.");
                    break;
                default:
                    System.out.println("Opción no válida, intente nuevamente.");
            }
        } while (opcion != 4);
    }
}
