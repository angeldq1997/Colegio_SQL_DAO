package es.angeldam.model.DAO;

import es.angeldam.model.connection.MySQLConnection;
import es.angeldam.model.entity.Professor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProfessorDAO {
    private static final String SQL_FIND_ALL = "SELECT * FROM profesor";
    private static final String SQL_FIND_BY_ID = "SELECT * FROM profesor WHERE idProfesor = ?";

    private static final String SQL_GET_ALL_BY_ID_ALUMNO = "SELECT DISTINCT p.* FROM profesor p " +
            "INNER JOIN asignatura asig ON p.idProfesor = asig.idProfesor " +
            "INNER JOIN matricula m ON m.idAsignatura = asig.idAsignatura " +
            "INNER JOIN alumno a ON m.idAlumno = a.idAlumno " +
            "WHERE a.idAlumno = ?";

    private static final String SQL_GET_ALL_WITH_X_SUBJECTS = "SELECT p.* FROM profesor p " +
            "INNER JOIN asignatura asig ON p.idProfesor = asig.idProfesor " +
            "GROUP BY p.idProfesor HAVING COUNT(asig.idAsignatura) >= ?";
    /*
    private static final String SQL_SAVE = "INSERT INTO asignatura (idAsignatura, fecha_matriculacion, nota) = ?, ?, ?, ?";
    private static final String SQL_UPDATE = "UPDATE matricula SET idAlumno = ?, idAsignatura = ?, fecha_matriculacion = ?, nota = ? WHERE idAlumno = ? AND idAsignatura = ? AND fecha_matriculacion = ?";
    private static final String SQL_DELETE = "DELETE FROM matricula WHERE idMatricula = ?";
     */

    public List<Professor> getAllWithXSubjects(int numberSubjects) throws SQLException {
        List<Professor> professorList = new ArrayList<>();
        Professor professor = null;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return professorList;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_ALL_WITH_X_SUBJECTS) ) {
            ps.setInt(1 , numberSubjects);
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                professor = new Professor(
                        rs.getInt("idProfesor"),
                        rs.getString("nombre"),
                        rs.getString("apellidos")
                );
                professorList.add(professor);
            }
        }
        return professorList;
    }

    public List<Professor> getByIdAlumno (int idAlumno) throws SQLException{
        List<Professor> professorList = new ArrayList<>();
        Professor professor = null;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return professorList;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_ALL_BY_ID_ALUMNO) ) {
            ps.setInt(1 , idAlumno);
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                professor = new Professor(
                        rs.getInt("idProfesor"),
                        rs.getString("nombre"),
                        rs.getString("apellidos")
                );
                professorList.add(professor);
            }
        }
        return professorList;
    }

    public Professor getById(int idProfesor) throws SQLException {
        Professor professor = null;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return professor;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_FIND_BY_ID) ) {
            ps.setInt(1 , idProfesor);
            ResultSet rs = ps.executeQuery();
            if ( rs.next() ) {
                professor = new Professor(
                        rs.getInt("idProfesor"),
                        rs.getString("nombre"),
                        rs.getString("apellidos")
                );
            }
        }
        return professor;
    }
}