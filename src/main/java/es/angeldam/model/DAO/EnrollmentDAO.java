package es.angeldam.model.DAO;

import es.angeldam.model.connection.MySQLConnection;
import es.angeldam.model.entity.Student;
import es.angeldam.model.entity.Enrollment;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentDAO {
    private static final String SQL_GET_ALL = "SELECT * FROM matricula";
    private static final String SQL_GET_ALL_BY_ID_STUDENT = "SELECT * FROM matricula WHERE idAlumno = ?";
    private static final String SQL_SAVE = "INSERT INTO matricula (idAlumno, idAsignatura, fecha_matriculacion, nota) = ?, ?, ?, ?";
    private static final String SQL_UPDATE = "UPDATE matricula SET idAlumno = ?, idAsignatura = ?, fecha_matriculacion = ?, nota = ? WHERE idAlumno = ? AND idAsignatura = ? AND fecha_matriculacion = ?";
    private static final String SQL_DELETE = "DELETE FROM matricula WHERE idMatricula = ?";

    private static final String SQL_GET_ONLY_PASSED_ORDERED_BY_GRADE = "SELECT m.* FROM matricula m " +
            "INNER JOIN alumno a ON m.idAlumno = a.idAlumno " +
            "WHERE a.idAlumno = ? AND m.nota >= 5 ORDER BY m.nota";

    private static final String SQL_GET_WITHOUT_GRADE = "SELECT m.* FROM matricula m " +
            "INNER JOIN asignatura asig ON m.idAsignatura = asig.idAsignatura " +
            "INNER JOIN profesor p ON p.idProfesor = asig.idProfesor" +
            "WHERE p.idProfesor = ? AND m.nota IS NULL";

    public List<Enrollment> getAllWithoutGradeByIdProfesor(int idProfesor) throws SQLException{
        List<Enrollment> enrollmentList = new ArrayList<>();
        Enrollment enrollment = null;
        ProfessorDAO professorDAO = new ProfessorDAO();
        SubjectDAO subjectDAO = new SubjectDAO();
        StudentDAO studentDAO = new StudentDAO();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return enrollmentList;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_WITHOUT_GRADE) ) {
            ps.setInt(1, idProfesor);
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                enrollment = new Enrollment(
                        studentDAO.getById(rs.getInt("idAlumno")),
                        subjectDAO.getById(rs.getInt("idAsignatura")),
                        rs.getDate("fecha_matriculacion"),
                        rs.getDouble("nota")
                );
                enrollmentList.add(enrollment);
            }
        }
        return enrollmentList;
    }

    public List<Enrollment> getOnlyPassed(int idAlumno) throws SQLException {
        List<Enrollment> enrollmentList = new ArrayList<>();
        Enrollment enrollment = null;
        SubjectDAO subjectDAO = new SubjectDAO();
        StudentDAO studentDAO = new StudentDAO();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return enrollmentList;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_ONLY_PASSED_ORDERED_BY_GRADE) ) {
            ps.setInt(1 , idAlumno);
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                enrollment = new Enrollment(
                        studentDAO.getById(idAlumno),
                        subjectDAO.getById(rs.getInt("idAsignatura")),
                        rs.getDate("fecha_matriculacion"),
                        rs.getDouble("nota")
                );
                enrollmentList.add(enrollment);
            }
        }
        return enrollmentList;
    }

    public List<Enrollment> getAllByStudent(Student student) throws SQLException {
        List<Enrollment> enrollmentList = new ArrayList<>();
        Enrollment enrollment = null;
        SubjectDAO subjectDAO = new SubjectDAO();
        Connection conn = MySQLConnection.getConnection();
        if (conn == null){
            return enrollmentList;
        }
        try ( PreparedStatement ps = conn.prepareStatement(SQL_GET_ALL_BY_ID_STUDENT) ) {
            ps.setInt(1 , student.getIdAlumno());
            ResultSet rs = ps.executeQuery();
            while ( rs.next() ) {
                enrollment = new Enrollment(
                        student,
                        subjectDAO.getById(rs.getInt("idAsignatura")),
                        rs.getDate("fecha_matriculacion"),
                        rs.getDouble("nota")
                );
                enrollmentList.add(enrollment);
            }
        }
        return enrollmentList;
    }
}