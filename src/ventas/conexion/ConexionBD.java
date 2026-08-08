
package ventas.conexion;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexionBD {

    private static final String RUTA_PROPERTIES = "resources/db.properties";
    private static Properties propiedades;

    private ConexionBD(){}

    private static Properties cargarPropiedades(){
        if(propiedades == null){
            propiedades = new Properties();
            try (FileInputStream in = new FileInputStream(RUTA_PROPERTIES)) {
                propiedades.load(in);
            } catch (IOException ex) {
                throw new RuntimeException("No se pudo leer " + RUTA_PROPERTIES, ex);
            }
        }
        return propiedades;
    }

    public static Connection obtenerConexion() throws SQLException {
        Properties props = cargarPropiedades();
        String url = props.getProperty("db.url");
        String usuario = props.getProperty("db.user");
        String password = props.getProperty("db.password");
        return DriverManager.getConnection(url, usuario, password);
    }
}
