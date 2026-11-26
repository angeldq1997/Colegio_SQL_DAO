import es.angeldam.model.DAO.ProfessorDAO;
import es.angeldam.model.DAO.StudentDAO;
import es.angeldam.model.DAO.SubjectDAO;
import es.angeldam.model.DAO.EnrollmentDAO;

import java.sql.SQLException;

public class Test1 {
    public void main(String[] args) {
        StudentDAO studentDAO = new StudentDAO();
        SubjectDAO subjectDAO = new SubjectDAO();
        ProfessorDAO professorDAO = new ProfessorDAO();
        EnrollmentDAO enrollmentDAO =  new EnrollmentDAO();
        try {
            //1: Get all students by subject name
            System.out.println("\n\nAll students with subject name \"Matemáticas\": ");
            studentDAO.getAllBySubjectName("Matemáticas").forEach(System.out::println);

            //2: Get all subjects with an enrollment without grade, no repeats
            System.out.println("\n\nAll subjects with an enrollment without grade: ");
            subjectDAO.getSubjectWithoutGrade().forEach(System.out::println);

            //3: Get all professors by idAlumno without repeats
            System.out.println("\n\nAll professors with idAlumno = 1: ");
            professorDAO.getByIdAlumno(1).forEach(System.out::println);

            //4: Get all enrollments with grade >= 5 ordered by grade
            System.out.println("\n\nAll enrollments passed of student which id is 1: ");
            enrollmentDAO.getOnlyPassed(1).forEach(System.out::println);

            //5: Get all students in any subject by idProfesor, no repeats
            System.out.println("\n\nAll students within a subject filtering with idProfesor = 2: ");
            studentDAO.getAllByIdProfesor(2).forEach(System.out::println);

            //6: Get all professors with at least x subjects
            System.out.println("\n\nAll professors with at least three subjects: ");
            professorDAO.getAllWithXSubjects(3).forEach(System.out::println);

            //7: Get all enrollments without a grade from profesorId
            System.out.println("\n\nAll enrollments without grade from profesorId 1: ");
            enrollmentDAO.getAllWithoutGradeByIdProfesor(1).forEach(System.out::println);

            //8: Get all subjects with an enrollment of a student ordered by name
            System.out.println("\n\nAll subjects with an enrollment with one student: ");
            subjectDAO.getAllSubjectsByIdStudent(1).forEach(System.out::println);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
