import java.sql.*;

public class TestConnection {
    public void main(String[] args) {
        String url = "jdbc:mysql://localhost:3307/colegio";
        String user = "root";
        String password = "root";

        try (Connection conn = DriverManager.getConnection(url, user, password)) {
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM Alumno");

            while ( rs.next() ) {
                String id = rs.getString("idAlumno");
                String name = rs.getString("nombre");
                String surname = rs.getString("apellidos");
                int age = rs.getInt("edad");
                System.out.println(id + " " + name + " " + surname + " con: " + age);
            }

        } catch (SQLTimeoutException e1) {
            System.out.println("Error with the time of accessing the database");
        } catch (SQLException e2) {
            System.out.println();
        }
    }
}