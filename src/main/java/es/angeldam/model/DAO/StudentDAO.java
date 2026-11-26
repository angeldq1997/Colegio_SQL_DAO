package es.angeldam.model.DAO;

import es.angeldam.model.connection.MySQLConnection;
import es.angeldam.model.entity.Student;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
    private static final String SQL_GET_ALL = "SELECT * FROM alumno";
    private static final String SQL_GET_BY_ID = "SELECT * FROM alumno WHERE idAlumno = ?";
    private static final String SQL_SAVE = "INSERT INTO alumno (nombre, apellidos, edad) = ?, ?, ?";
    private static final String SQL_UPDATE = "UPDATE Alumno SET nombre = ?, apellidos = ?, edad = ? WHERE idAlumno = ?";
    private static final String SQL_DELETE = "DELETE FROM alumno WHERE idAlumno = ?";

    private static final String SQL_GET_ALL_BY_SUBJECT_NAME = "SELECT a.* FROM matricula m " +
            "INNER JOIN Asignatura asig ON m.idAsignatura = asig.idAsignatura " +
            "INNER JOIN Alumno a ON m.idAlumno = a.idAlumno " +
            "WHERE asig.nombre = ? ORDER BY a.apellidos, a.nombre";

    private static final String SQL_GET_ALL_BY_ID_PROFESOR = "SELECT DISTINCT a.* FROM alumno a " +
            "INNER JOIN matricula m ON m.idAlumno = a.idAlumno " +
            "INNER JOIN asignatura asig ON m.idAsignatura = asig.idAsignatura " +
            "INNER JOIN profesor p ON p.idProfesor = asig.idProfesor " +
            "WHERE asig.idProfesor = ? ORDER BY a.idAlumno";

    public List<Student> getAll() throws SQLException{
        List<Student> students = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return students;
        }
        try ( Statement st = conn.createStatement() ) {
            ResultSet rs = st.executeQuery(SQL_GET_ALL);
            while ( rs.next() ) {
                Student student = new Student(
                        rs.getInt("idAlumno"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getInt("edad")
                );
                students.add(student);
            }
        }
        return students;
    }

    public List<Student> getAllByIdProfesor(int idProfesor) throws SQLException{
        List<Student> students = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return students;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_ALL_BY_ID_PROFESOR) ) {
            ps.setInt(1, idProfesor);
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                Student student = new Student(
                        rs.getInt("idAlumno"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getInt("edad")
                );
                students.add(student);
            }
        }
        return students;
    }

    public List<Student> getAllBySubjectName(String subjectName) throws SQLException{
        List<Student> students = new ArrayList<>();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return students;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_ALL_BY_SUBJECT_NAME) ) {
            ps.setString(1, subjectName);
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                Student student = new Student(
                        rs.getInt("idAlumno"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getInt("edad")
                );
                students.add(student);
            }
        }
        return students;
    }

    public Student getById(int idAlumno) throws SQLException{
        Student student = null;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return student;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_BY_ID) ) {
            ps.setInt(1 , idAlumno);
            ResultSet rs = ps.executeQuery();
            if ( rs.next() ) {
                student = new Student(
                        rs.getInt("idAlumno"),
                        rs.getString("nombre"),
                        rs.getString("apellidos"),
                        rs.getInt("edad")
                );
            }
        }
        return student;
    }

    public Student findByIdEager (int idAlumno) throws SQLException{
        Student student = getById(idAlumno);
        if (student != null){
            EnrollmentDAO enrollmentDAO =  new EnrollmentDAO();
            student.setMatriculas(enrollmentDAO.getAllByStudent(student));
        }
        return student;
    }

    public boolean saveStudent (Student student) throws SQLException{
        boolean stateSave = false;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return stateSave;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_SAVE) ) {
            ps.setString(1, student.getNombre());
            ps.setString(2, student.getApellidos());
            ps.setInt(3, student.getEdad());
            if ( ps.executeUpdate() == 0 ){
                return false;
            }
        }
        return true;
    }

    public boolean updateStudent (Student student) throws SQLException{
        boolean stateSave = false;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return stateSave;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_UPDATE) ) {
            ps.setString(1, student.getNombre());
            ps.setString(2, student.getApellidos());
            ps.setInt(3, student.getEdad());
            ps.setInt(4, student.getIdAlumno());
            if ( ps.executeUpdate() == 0 ){
                return false;
            }
        }
        return true;
    }

    public boolean removeStudent (Student student) throws SQLException{
        boolean stateSave = false;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return stateSave;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_DELETE) ) {
            ps.setInt(1, student.getIdAlumno());
            if ( ps.executeUpdate() == 0 ){
                return false;
            }
        }
        return true;
    }
}