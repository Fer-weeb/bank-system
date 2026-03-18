public class Cuenta {
    private String titular;
    private String numeroCuenta;
    private double saldo;

    public Cuenta(String titular, String numeroCuenta, double saldo) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldo;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            System.out.println("❌ El monto debe ser mayor a cero.");
            return;
        }
        saldo += monto;
        System.out.printf("✅ Depósito exitoso. Nuevo saldo: $%.2f%n", saldo);
    }

    public void retirar(double monto) {
        if (monto <= 0) {
            System.out.println("❌ El monto debe ser mayor a cero.");
            return;
        }
        if (saldo >= monto) {
            saldo -= monto;
            System.out.printf("✅ Retiro exitoso. Nuevo saldo: $%.2f%n", saldo);
        } else {
            System.out.printf("❌ Fondos insuficientes. Saldo actual: $%.2f%n", saldo);
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTitular() {
        return titular;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public void mostrarInfo() {
        System.out.println("┌─────────────────────────────┐");
        System.out.printf("│ Titular : %-18s │%n", titular);
        System.out.printf("│ Cuenta  : %-18s │%n", numeroCuenta);
        System.out.printf("│ Saldo   : $%-17.2f │%n", saldo);
        System.out.println("└─────────────────────────────┘");
    }
}
