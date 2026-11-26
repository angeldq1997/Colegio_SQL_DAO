package es.angeldam.model.entity;

import java.util.List;
import java.util.Objects;

public class Student {

    private int idAlumno;
    private String nombre;
    private String apellidos;
    private int edad;
    private List<Enrollment> matriculas;

    public Student() {
    }

    public Student(int idAlumno, String nombre, String apellidos, int edad) {
        this.idAlumno = idAlumno;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
    }

    public Student(int idAlumno, String nombre, String apellidos, int edad, List<Enrollment> matriculas) {
        this.idAlumno = idAlumno;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.edad = edad;
        this.matriculas = matriculas;
    }

    public int getIdAlumno() {
        return idAlumno;
    }

    public void setIdAlumno(int idAlumno) {
        this.idAlumno = idAlumno;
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

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public List<Enrollment> getMatriculas() {
        return matriculas;
    }

    public void setMatriculas(List<Enrollment> matriculas) {
        this.matriculas = matriculas;
    }

    @Override
    public String toString() {
        return "Student{" +
                "idAlumno=" + idAlumno +
                ", nombre='" + nombre + '\'' +
                ", apellidos='" + apellidos + '\'' +
                ", edad=" + edad;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Student student)) return false;
        return idAlumno == student.idAlumno && Objects.equals(nombre, student.nombre) && Objects.equals(apellidos, student.apellidos);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idAlumno, nombre, apellidos);
    }
}