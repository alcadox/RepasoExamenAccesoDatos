import java.sql.*;
import java.util.Scanner;

public class ResultSetMetaDataPrueba {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:postgresql://localhost:5432/practica";

        try (
                Connection conexion = DriverManager.getConnection(url, "postgres", "oretania");
                Statement sentencia = conexion.createStatement()
        ){

            System.out.print("Introduce la consulta: ");
            String consulta = sc.nextLine();

            if (!consulta.isEmpty()){

                ResultSet rs = sentencia.executeQuery(consulta);
                System.out.println("Ejecutando consulta....");

                ResultSetMetaData meta = rs.getMetaData();

                int numeroColumnas = meta.getColumnCount();
                System.out.println("Número de columnas: " + numeroColumnas);

                while (rs.next()){
                    for (int i = 1; i < numeroColumnas; i++) {
                        System.out.println("Valor: " + rs.getString(i));
                    }
                }
            }

        } catch (SQLException a){
            System.out.println("Error: " + a.getMessage());
        }

    }

}
