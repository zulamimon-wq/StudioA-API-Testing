public class UsuarioServicio {

    // 1. Servicio de Registro (Punto 1 de la lista)
    public String registrarNuevoUsuario(String nombre, String correo, String clave) {
        // 3. Validaciones (Punto 3 de la lista)
        if (nombre.isEmpty() || correo.isEmpty() || clave.isEmpty()) {
            return "Error: Faltan datos por llenar.";
        }
        return "Usuario " + nombre + " registrado en StudioA exitosamente.";
    }

    // 2. Servicio de Inicio de Sesión (Punto 2 de la lista)
    public boolean iniciarSesion(String correo, String clave) {
        // Validación de campos vacíos
        if (correo.equals("admin@studioa.com") && clave.equals("admin123")) {
            return true; // Login correcto
        }
        return false; // Login fallido
    }
}