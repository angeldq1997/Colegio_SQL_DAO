package es.angeldam.model.entity;

import java.sql.Date;
import java.util.Objects;

public class Enrollment {

    private Student student;
    private Subject subject;
    private Date fecha_matriculacion;
    private Double nota;

    public Enrollment() {
    }

    public Enrollment(Student student, Subject subject, Date fecha_matriculacion, Double nota) {
        this.student = student;
        this.subject = subject;
        this.fecha_matriculacion = fecha_matriculacion;
        this.nota = nota;
    }

    public Student getStudent() {
        return student;
    }

    public void setStudent(Student student) {
        this.student = student;
    }

    public Subject getSubject() {
        return subject;
    }

    public void setSubject(Subject subject) {
        this.subject = subject;
    }

    public Date getFecha_matriculacion() {
        return fecha_matriculacion;
    }

    public void setFecha_matriculacion(Date fecha_matriculacion) {
        this.fecha_matriculacion = fecha_matriculacion;
    }

    public Double getNota() {
        return nota;
    }

    public void setNota(Double nota) {
        this.nota = nota;
    }

    @Override
    public String toString() {
        return "Enrollment{" +
                "student=" + student +
                ", subject=" + subject +
                ", fecha_matriculacion=" + fecha_matriculacion +
                ", nota=" + nota +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Enrollment enrollment)) return false;
        return Objects.equals(student, enrollment.student) && Objects.equals(subject, enrollment.subject) && Objects.equals(fecha_matriculacion, enrollment.fecha_matriculacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(student, subject, fecha_matriculacion);
    }
}