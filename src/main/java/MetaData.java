import java.sql.*;

public class MetaData {

    public static void main(String[] args) {

        //-----------URLS BASES DE DATOS---------
        String url = "jdbc:postgresql://localhost:5432/practica";

        try{

            //-----RESULT SET-----
            ResultSet rs;

            //------Establecemos la conexión-------
            Connection conexion = DriverManager.getConnection(url, "postgres", "oretania");

            //------------------------------------  METADATA  ----------------------------
            DatabaseMetaData databaseMetaData = conexion.getMetaData();

            // INFORMACIÓN BÁSICA
           String nombreDb = databaseMetaData.getDatabaseProductName();
           String driverDb = databaseMetaData.getDriverName();
           String urlDb = databaseMetaData.getURL();
           String usuarioDb = databaseMetaData.getUserName();

            System.out.println("================== INFORMACIÓN DE LA BASE DE DATOS ==================");
            System.out.println("Nombre de la base de datos: " + nombreDb);
            System.out.println("Driver de la base de datos: " + driverDb);
            System.out.println("URL de la base de datos: " + urlDb);
            System.out.println("Usuario actual de la base de datos: " + usuarioDb);

            // INFORMACIÓN DE TABLAS Y VISTAS
            rs = databaseMetaData.getTables(null, "public", null, null);
            System.out.println("================== INFORMACIÓN DE LAS TABLAS Y VISTAS ==================");

            while (rs.next()){
                String catalogo = rs.getString(1);
                String esquema = rs.getString(2);
                String tabla = rs.getString(3);
                String tipo = rs.getString(4);

                System.out.println("Catálogo: " + catalogo);
                System.out.println("Esquema: " + esquema);
                System.out.println("Tabla: " + tabla);
                System.out.println("Tipo: " + tipo + "\n");
            }

        } catch (SQLException e){
            System.out.println("Error: " + e.getMessage());
        }

    }

}
