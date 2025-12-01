import java.sql.*;

public class PeparedStatementPrueba {

    public static void main(String[] args) {

        String url = "jdbc:postgresql://localhost/practica";

        try (
                Connection conexion = DriverManager.getConnection(url, "postgres", "oretania")
        ){

            String sql = "SELECT * FROM empleados WHERE emp_no = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);

            ps.setInt(1, 6);

            ResultSet rs = ps.executeQuery();
            while (rs.next()){
                System.out.println("Número del empleado: "  + rs.getString(1));
                System.out.println("Nombre del empleado: "  + rs.getString(2));
            }


        } catch (SQLException e){
            System.out.println("Error: " + e.getMessage());
        }

    }

}
