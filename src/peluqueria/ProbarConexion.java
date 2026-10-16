
package peluqueria;

import conexion.ConexionBD;
import java.sql.Connection;

public class ProbarConexion {

    public static void main(String[] args) {
        Connection conexion = ConexionBD.conectar();

        if (conexion != null) {
            System.out.println("La prueba de conexión fue exitosa.");

            try {
                conexion.close();
            } catch (Exception e) {
                System.out.println("Error al cerrar la conexión: " + e.getMessage());
            }
        } else {
            System.out.println("No se pudo conectar con la base de datos.");
        }
    }
}
