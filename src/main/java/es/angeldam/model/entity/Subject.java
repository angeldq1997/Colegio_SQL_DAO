package es.angeldam.model.entity;

import java.util.List;
import java.util.Objects;

public class Subject {

    private int idAsignatura;
    private String nombre;
    private Professor professor;
    private List<Enrollment> enrollmentList;

    public Subject() {
    }

    public Subject(int idAsignatura, String nombre, Professor professor) {
        this.idAsignatura = idAsignatura;
        this.nombre = nombre;
        this.professor = professor;
    }

    public Subject(int idAsignatura, String nombre, Professor professor, List<Enrollment> enrollmentList) {
        this.idAsignatura = idAsignatura;
        this.nombre = nombre;
        this.professor = professor;
        this.enrollmentList = enrollmentList;
    }

    public int getIdAsignatura() {
        return idAsignatura;
    }

    public void setIdAsignatura(int idAsignatura) {
        this.idAsignatura = idAsignatura;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public List<Enrollment> getTuitionList() {
        return enrollmentList;
    }

    public void setTuitionList(List<Enrollment> enrollmentList) {
        this.enrollmentList = enrollmentList;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Subject subject)) return false;
        return idAsignatura == subject.idAsignatura && Objects.equals(nombre, subject.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAsignatura, nombre);
    }

    @Override
    public String toString() {
        return "Subject{" +
                "idAsignatura=" + idAsignatura +
                ", nombre='" + nombre + '\'' +
                ", professor=" + professor +
                ", tuitionList=" + enrollmentList +
                '}';
    }
}