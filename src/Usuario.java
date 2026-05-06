/**
 * Clase Usuario
 * Demuestra sobrecarga de constructores y sobrecarga de métodos.
 * 
 * @author barroso gonzalo
 * @version 1.0
 */
public class Usuario {
    
    private String nombre;
    private int edad;
    private String correo;
    private int telefono;

    // 1. Constructor por defecto (sin parámetros)
    public Usuario() {
        this.nombre = "Usuario Anónimo";
        this.edad = 18;
        System.out.println("→ Se creó un usuario con valores por defecto.");
    }

    // 2. Constructor sobrecargado (solo con nombre)
    public Usuario(String nombre) {
        this.nombre = nombre;
        this.edad = 18;   // edad por defecto
        System.out.println("→ Usuario creado solo con nombre: " + nombre);
    }

    // 3. Constructor sobrecargado (nombre + edad)
    public Usuario(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
        System.out.println("→ Usuario creado con nombre y edad: " + nombre + " (" + edad + " años)");
    }

    // Método sobrecargado 1: solo con correo
    public void actualizarPerfil(String correo) {
        this.correo = correo;
        System.out.println("Perfil actualizado → Correo: " + correo);
    }

    // Método sobrecargado 2: con correo y teléfono
    public void actualizarPerfil(String correo, int telefono) {
        this.correo = correo;
        this.telefono = telefono;
        System.out.println("Perfil actualizado → Correo: " + correo + " | Teléfono: " + telefono);
    }

    // Método para mostrar toda la información del usuario
    public void mostrarInfo() {
        System.out.println("\n=== INFORMACIÓN DEL USUARIO ===");
        System.out.println("Nombre : " + nombre);
        System.out.println("Edad   : " + edad + " años");
        if (correo != null) {
            System.out.println("Correo : " + correo);
        }
        if (telefono != 0) {
            System.out.println("Teléfono: " + telefono);
        }
        System.out.println("================================");
    }

    // Método main para probar la sobrecarga
    public static void main(String[] args) {
        System.out.println("=== Probando sobrecarga de constructores y métodos ===\n");

        // Probando los 3 constructores
        Usuario u1 = new Usuario();
        Usuario u2 = new Usuario("Ana López");
        Usuario u3 = new Usuario("Carlos Pérez", 25);

        // Probando los 2 métodos actualizarPerfil (sobrecarga)
        u3.actualizarPerfil("carlos@email.com");
        u2.actualizarPerfil("ana@email.com", 1122334455);

        // Mostrar información
        u1.mostrarInfo();
        u2.mostrarInfo();
        u3.mostrarInfo();
    }
}