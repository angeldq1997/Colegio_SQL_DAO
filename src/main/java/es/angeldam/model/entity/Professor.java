package es.angeldam.model.entity;

import java.util.List;
import java.util.Objects;

public class Professor {

    private int idProfesor;
    private String nombre;
    private String apellidos;
    private List<Subject> subjects;

    public Professor() {
    }

    public Professor(int idProfesor, String nombre, String apellidos, List<Subject> subjects) {
        this.idProfesor = idProfesor;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.subjects = subjects;
    }

    public Professor(int idProfesor, String nombre, String apellidos) {
        this.idProfesor = idProfesor;
        this.nombre = nombre;
        this.apellidos = apellidos;
    }

    public int getIdProfesor() {
        return idProfesor;
    }

    public void setIdProfesor(int idProfesor) {
        this.idProfesor = idProfesor;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public List<Subject> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<Subject> subjects) {
        this.subjects = subjects;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Professor professor)) return false;
        return idProfesor == professor.idProfesor && Objects.equals(nombre, professor.nombre) && Objects.equals(apellidos, professor.apellidos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idProfesor, nombre, apellidos);
    }

    @Override
    public String toString() {
        return "Professor{" +
                "idProfesor=" + idProfesor +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", subjects=" + subjects +
                '}';
    }
}