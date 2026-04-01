package escena13;

public class Escena13 {

    public static void main(String[] args) {
        Principal ventana1 = new Principal(); // Crea la ventana principal
        ConexionBD bd = new ConexionBD(); // Instancia de la clase de conexión (aunque no se usa directamente)
        ConexionBD.conectar(); // Establece conexión con la base de datos
        ventana1.setVisible(true); // Muestra la ventana principal
    }
}
