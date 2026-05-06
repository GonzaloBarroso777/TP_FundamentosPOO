/**
 * Clase CuentaBancaria
 * Demuestra el uso correcto de encapsulación en Programación Orientada a Objetos.
 * Los datos sensibles están protegidos (private) y solo se accede a ellos mediante métodos públicos.
 * 
 * @author barroso gonzalo
 * @version 1.0
 */
public class CuentaBancaria {
    
    // campos privados - encapsulacion: nadie puede modificarlos directamente desde afuera
    private String numeroCuenta;
    private double saldo;

    // constructor con parámetros
    public CuentaBancaria(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        // validacion para evitar saldo negativo desde el inicio
        if (saldoInicial >= 0) {
            this.saldo = saldoInicial;
        } else {
            this.saldo = 0.0;
            System.out.println("Advertencia: Saldo inicial negativo no permitido. Se estableció en 0.");
        }
    }

    /**
     * metodo para depositar dinero con validación
     * @param monto cantidad a depositar
     */
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
            System.out.println("Depósito exitoso de $" + monto);
        } else {
            System.out.println("Error: No se puede depositar un monto negativo o cero.");
        }
    }

    // Getter - Permite ver el saldo sin poder modificarlo directamente
    public double getSaldo() {
        return saldo;
    }

    // Getter del número de cuenta
    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    // Método para mostrar información de la cuenta
    public void mostrarInfo() {
        System.out.println("=== Información de la Cuenta ===");
        System.out.println("Número de cuenta: " + numeroCuenta);
        System.out.println("Saldo actual: $" + saldo);
        System.out.println("================================");
    }
}