package escena13;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

    /**
     * Método para validar el inicio de sesión dependiendo del tipo de usuario.
     * Conecta con MySQL usando el usuario y contraseña proporcionados.
     *
     * @param tipoUsuario Tipo de usuario (Alumno, Docente, Control_escolar)
     * @param usuarioMySQL Correo electrónico (usado como usuario MySQL)
     * @param contrasena Contraseña del usuario
     * @return true si las credenciales son válidas, false en caso contrario
     */
    public boolean validarLogin(String tipoUsuario, String usuarioMySQL, String contrasena) {
        // Para tipo Alumno o Docente, se conecta usando el usuario MySQL
        if (tipoUsuario.equals("Alumno") || tipoUsuario.equals("Docente")) {
            try {
                Connection con = ConexionBD.conectar(usuarioMySQL, contrasena);
                if (con != null) {
                    // Si es alumno, guarda los datos globales
                    if (tipoUsuario.equals("Alumno")) {
                        ConexionBD.usuarioAlumno = usuarioMySQL;
                        ConexionBD.passAlumno = contrasena;
                    }
                    con.close(); // Cierra la conexión
                    return true;
                } else {
                    return false; // No se pudo conectar
                }
            } catch (SQLException e) {
                System.out.println("Error al conectar como " + tipoUsuario + ": " + e.getMessage());
                return false;
            }
        }
        // Si es Control_escolar, verifica en la tabla correspondiente
        if (tipoUsuario.equals("Control_escolar")) {
            String sql = "SELECT * FROM control_escolar WHERE correo = ? AND contrasena = ?";
            try (Connection con = ConexionBD.getConnection(); PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setString(1, usuarioMySQL);
                ps.setString(2, contrasena);
                ResultSet rs = ps.executeQuery();
                return rs.next();// Retorna true si hay coincidencia

            } catch (SQLException e) {
                System.err.println("Error en login de Control_escolar: " + e.getMessage());
                return false;
            }
        }

        return false;// Si no es ningún tipo válido
    }

    /**
     * Método para obtener el ID del usuario a partir de la contraseña. Aplica
     * para alumnos y docentes, cuyo formato de contraseña es 2025-ID.
     *
     * @param tipoUsuario Tipo de usuario (Alumno o Docente)
     * @param usuarioMySQL Usuario (correo)
     * @param contrasena Contraseña en formato 2025-ID
     * @return ID numérico del usuario, o -1 si no se pudo obtener
     */
    int obtenerIDUsuario(String tipoUsuario, String usuarioMySQL, String contrasena) {

        int id = -1;
        try {
            // Separamos la contraseña por el guion medio
            String[] partes = contrasena.split("-");
            if (partes.length == 2) {
                id = Integer.parseInt(partes[1]);// Obtenemos el segundo valor como ID
            }
        } catch (NumberFormatException e) {
            System.out.println("Error al extraer ID de la contraseña: " + e.getMessage());
        }
        return id;
    }
}
