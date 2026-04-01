package escena13;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBD {

    // Variables estáticas para guardar temporalmente el usuario y contraseña del alumno
    public static String usuarioAlumno = "";
    public static String passAlumno = "";

    public static Connection conectar() {
        String url = "jdbc:mysql://localhost:3306/escena13_6"; // URL de la base de datos
        String user = "Control_escolar"; // Usuario por defecto
        String pass = "123"; // Contraseña por defecto
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Cargar el driver de MySQL
            return DriverManager.getConnection(url, user, pass); // Retorna conexión exitosa
        } catch (ClassNotFoundException | SQLException e) {
            System.err.println("Error de conexión general: " + e.getMessage());
            return null; // Retorna null si ocurre un error
        }
    }

    public static Connection conectar(String usuario, String password) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");// Cargar el driver de MySQL
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/escena13_6", usuario, password);
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error al conectar con usuario dinámico: " + e.getMessage());
            return null;// Retorna null si ocurre un error
        }
    }

    public static Connection getConnection() {
        return conectar();
    }
}
