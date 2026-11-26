package es.angeldam.model.DAO;

import es.angeldam.model.connection.MySQLConnection;
import es.angeldam.model.entity.Student;
import es.angeldam.model.entity.Subject;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectDAO {
    private static final String SQL_GET_ALL = "SELECT * FROM asignatura";
    private static final String SQL_GET_BY_ID = "SELECT * FROM asignatura WHERE idAsignatura = ?";

    private static final String SQL_GET_WITHOUT_GRADE = "SELECT DISTINCT asig.* FROM matricula m " +
                "INNER JOIN asignatura asig ON m.idAsignatura = asig.idAsignatura " +
                "WHERE m.nota IS NULL ORDER BY asig.nombre";

    private static final String SQL_GET_ALL_BY_ID_STUDENT = "SELECT asig.* FROM asignatura asig " +
            "INNER JOIN matricula m ON m.idAsignatura = asig.idAsignatura " +
            "INNER JOIN alumno a ON m.idAlumno = a.idAlumno " +
            "WHERE a.idAlumno = ? ORDER BY asig.nombre";
    /*
    private static final String SQL_SAVE = "INSERT INTO asignatura (idAsignatura, fecha_matriculacion, nota) = ?, ?, ?, ?";
    private static final String SQL_UPDATE = "UPDATE matricula SET idAlumno = ?, idAsignatura = ?, fecha_matriculacion = ?, nota = ? WHERE idAlumno = ? AND idAsignatura = ? AND fecha_matriculacion = ?";
    private static final String SQL_DELETE = "DELETE FROM matricula WHERE idMatricula = ?";
     */

    public List<Subject> getAllSubjectsByIdStudent(int idAlumno) throws SQLException{
        List<Subject> subjectList = new ArrayList<>();
        ProfessorDAO professorDAO = new ProfessorDAO();
        Subject subject = null;
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return subjectList;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_ALL_BY_ID_STUDENT) ) {
            ps.setInt(1 , idAlumno);
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                subject = new Subject (
                        rs.getInt("idAsignatura"),
                        rs.getString("nombre"),
                        professorDAO.getById(rs.getInt("idProfesor"))
                );
                subjectList.add(subject);
            }
        }
        return subjectList;
    }

    public List<Subject> getSubjectWithoutGrade() throws SQLException{
        List<Subject> subjectList = new ArrayList<>();
        Subject subject = null;
        ProfessorDAO professorDAO = new ProfessorDAO();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return subjectList;
        }
        try ( Statement st = conn.createStatement() ) {
            ResultSet rs = st.executeQuery(SQL_GET_WITHOUT_GRADE);
            while ( rs.next() ) {
                subject = new Subject(
                        rs.getInt("idAsignatura"),
                        rs.getString("nombre"),
                        professorDAO.getById(rs.getInt("idProfesor"))
                );
                subjectList.add(subject);
            }
        }
        return subjectList;
    }

    public Subject getById(int idAsignatura) throws SQLException {
        Subject subject = null;
        ProfessorDAO professorDAO = new ProfessorDAO();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return subject;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_BY_ID) ) {
            ps.setInt(1 , idAsignatura);
            ResultSet rs = ps.executeQuery();
            if ( rs.next() ) {
                subject = new Subject(
                        rs.getInt("idAsignatura"),
                        rs.getString("nombre"),
                        professorDAO.getById(rs.getInt("idProfesor"))
                );
            }
        }
        return subject;
    }
}
