import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Banco banco = new Banco();

        while (true) {
            System.out.println("\n╔══════════════════════════╗");
            System.out.println("║     🏦  BANCO JAVA       ║");
            System.out.println("╠══════════════════════════╣");
            System.out.println("║ 1. Crear cuenta          ║");
            System.out.println("║ 2. Ver cuentas           ║");
            System.out.println("║ 3. Depositar             ║");
            System.out.println("║ 4. Retirar               ║");
            System.out.println("║ 5. Ver saldo             ║");
            System.out.println("║ 6. Salir                 ║");
            System.out.println("╚══════════════════════════╝");
            System.out.print("Opción: ");

            int op;
            try {
                op = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Ingresa un número válido.");
                continue;
            }

            if (op == 1) {
                System.out.print("Nombre del titular: ");
                String nombre = sc.nextLine().trim();

                double saldo = 0;
                System.out.print("Saldo inicial: $");
                try {
                    saldo = Double.parseDouble(sc.nextLine().trim());
                } catch (NumberFormatException e) {
                    System.out.println("⚠️  Monto inválido. Se asignará saldo $0.00");
                }

                String numero = banco.generarNumeroCuenta();
                Cuenta nueva = new Cuenta(nombre, numero, saldo);
                banco.agregarCuenta(nueva);

            } else if (op == 2) {
                banco.mostrarCuentas();

            } else if (op == 3 || op == 4 || op == 5) {
                if (!banco.hayCuentas()) {
                    System.out.println("⚠️  No hay cuentas registradas.");
                    continue;
                }

                System.out.print("Número de cuenta (ej: CTA-1001): ");
                String numCuenta = sc.nextLine().trim();
                Cuenta cuenta = banco.buscarCuenta(numCuenta);

                if (cuenta == null) {
                    System.out.println("❌ Cuenta no encontrada.");
                    continue;
                }

                if (op == 3) {
                    System.out.print("Monto a depositar: $");
                    try {
                        double monto = Double.parseDouble(sc.nextLine().trim());
                        cuenta.depositar(monto);
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️  Monto inválido.");
                    }

                } else if (op == 4) {
                    System.out.print("Monto a retirar: $");
                    try {
                        double monto = Double.parseDouble(sc.nextLine().trim());
                        cuenta.retirar(monto);
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️  Monto inválido.");
                    }

                } else {
                    System.out.printf("💰 Saldo de %s: $%.2f%n",
                        cuenta.getTitular(), cuenta.getSaldo());
                }

            } else if (op == 6) {
                System.out.println("👋 ¡Hasta luego!");
                sc.close();
                break;

            } else {
                System.out.println("⚠️  Opción inválida.");
            }
        }
    }
}
