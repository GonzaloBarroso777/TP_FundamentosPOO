/**
 * Clase Reporte
 * Demuestra métodos con y sin retorno, y el uso de argumentos variables (var-args).
 * 
 * @author barroso gonzalo
 * @version 1.0
 */
public class Reporte {

    // Método sin retorno (void) - solo imprime
    public void generarEncabezado() {
        System.out.println("====================================");
        System.out.println("          REPORTE DEL SISTEMA       ");
        System.out.println("====================================");
    }

    // Método con retorno (devuelve un String)
    public String obtenerCuerpo() {
        return "Este es el cuerpo principal del reporte.\n" +
               "Generado correctamente el día de hoy.";
    }

    // Método con argumentos variables (var-args)
    public void agregarSecciones(String... secciones) {
        System.out.println("\nSecciones incluidas en el reporte:");
        
        if (secciones.length == 0) {
            System.out.println("   No se recibieron secciones.");
            return;
        }
        
        // Recorremos las secciones con for-each
        for (String seccion : secciones) {
            System.out.println("   • " + seccion);
        }
    }

    // Método main para probar la clase Reporte
    public static void main(String[] args) {
        Reporte reporte = new Reporte();
        
        reporte.generarEncabezado();
        System.out.println(reporte.obtenerCuerpo());
        
        // Probando var-args con diferentes cantidades de argumentos
        reporte.agregarSecciones("Usuarios", "Ventas", "Inventario", "Finanzas");
        reporte.agregarSecciones("Solo una sección");
        reporte.agregarSecciones();   // Sin pasar ningún argumento
    }
}
