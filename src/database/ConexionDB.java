
package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class ConexionDB {
    //configuración de la conexión
    private static String user = "root";
    private static String password = "jxh25DW089?";
    //definimos la ubicación de la BD y añadimos parametros, useSSL=false (para no usar SSL), serverTimezone=UTC (evitamos errores de zonas horarias), allowPublicKeyRetrieval=true (permite un autenticación más flexible) y useUnicode=true&characterEncoding=UTF-8(asegura compatibiladad con ñ y tildes etc)
    private static String url = "jdbc:mysql://localhost:3306/cine_bd" + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true&useUnicode=true&characterEncoding=UTF-8";
    
    //método static para obtener la conexión
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }
    
}
