import java.util.ArrayList;

public class Banco {
    private ArrayList<Cuenta> cuentas = new ArrayList<>();
    private int contadorCuentas = 1000;

    public String generarNumeroCuenta() {
        contadorCuentas++;
        return "CTA-" + contadorCuentas;
    }

    public void agregarCuenta(Cuenta cuenta) {
        cuentas.add(cuenta);
        System.out.println("✅ Cuenta creada: " + cuenta.getNumeroCuenta());
    }

    public Cuenta buscarCuenta(String numeroCuenta) {
        for (Cuenta c : cuentas) {
            if (c.getNumeroCuenta().equalsIgnoreCase(numeroCuenta)) {
                return c;
            }
        }
        return null;
    }

    public void mostrarCuentas() {
        if (cuentas.isEmpty()) {
            System.out.println("⚠️  No hay cuentas registradas.");
            return;
        }
        System.out.println("\n📋 CUENTAS REGISTRADAS:");
        for (Cuenta c : cuentas) {
            c.mostrarInfo();
        }
    }

    public boolean hayCuentas() {
        return !cuentas.isEmpty();
    }
}
