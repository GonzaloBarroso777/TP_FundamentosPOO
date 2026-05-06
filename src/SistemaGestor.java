/**
 * Clase SistemaGestor
 * 
 * Esta clase representa el sistema principal de gestión.
 * Se encarga de manejar configuraciones globales y operaciones básicas.
 * 
 * @author barroso gonzalo
 * @version 1.0
 */
public class SistemaGestor {

    // campo constante: pertenece a la clase (static) y no se puede modificar (final)
    public static final int MAX_CONEXIONES = 10;

    /**
     * metodo que muestra el valor de la constante MAX_CONEXIONES
     */
    public static void mostrarMaxConexiones() {
        System.out.println("El máximo de conexiones permitidas es: " + MAX_CONEXIONES);
        
        // explicacion:
        // - static: pertenece a la clase, no a cada objeto
        // - final : es una constante, su valor nunca puede cambiar
    }

        public static void main(String[] args) {
        System.out.println("=== Iniciando Sistema Gestor ===\n");
        
        // prueba de CuentaBancaria
        CuentaBancaria cuenta1 = new CuentaBancaria("123456789", 5000.0);
        cuenta1.mostrarInfo();
        
        cuenta1.depositar(1500.50);
        cuenta1.depositar(-300);   // esto deberia dar error
        
        System.out.println("Saldo final: $" + cuenta1.getSaldo());
    }
}