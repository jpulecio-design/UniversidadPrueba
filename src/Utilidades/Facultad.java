/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utilidades;

import java.util.ArrayList;

public class Facultad {

    private int idFacultad;
    private String nombre_facultad;
    private int numero_programas;
    private ArrayList<Curso> cursos = new ArrayList<>();
    private ArrayList<Profesor> lista_profesores = new ArrayList<>();

    public Facultad(int idFacultad, String nombre_facultad, int numero_programas) {
        this.idFacultad = idFacultad;
        this.nombre_facultad = nombre_facultad;
        this.numero_programas = numero_programas;
    }

    // Getters y setters
    public int getIdFacultad() {
        return idFacultad;
    }

    public void setIdFacultad(int idFacultad) {
        this.idFacultad = idFacultad;
    }

    public String getNombre_facultad() {
        return nombre_facultad;
    }

    public void setNombre_facultad(String nombre_facultad) {
        this.nombre_facultad = nombre_facultad;
    }

    public int getNumero_programas() {
        return numero_programas;
    }

    public void setNumero_programas(int numero_programas) {
        this.numero_programas = numero_programas;
    }

    public ArrayList<Profesor> getLista_profesores() {
        return lista_profesores;
    }

    public ArrayList<Curso> getCursos() {
        return cursos;
    }

    public void removerProfesor(Profesor profesor) {
        if (profesor != null && lista_profesores.contains(profesor)) {
            lista_profesores.remove(profesor);
            profesor.setFacultad(null); //  limpia la referencia inversa
        }
    }

    // relaciones
    public void asignarProfesor(Profesor profesor) {
        if (!lista_profesores.contains(profesor)) {
            lista_profesores.add(profesor);
            profesor.setFacultad(this);
        }
    }

    public void agregarCurso(Curso curso) {
        if (!cursos.contains(curso)) {
            cursos.add(curso);
        }
    }

    public void asignarCurso(Curso curso) {
        if (curso != null && !cursos.contains(curso)) {
            cursos.add(curso);
            curso.setFacultad(this);
        }
    }

// remueve un curso de esta facultad 
    public void removerCurso(Curso curso) {
        if (curso != null && cursos.contains(curso)) {
            cursos.remove(curso);
            curso.setFacultad(null);
        }
    }

    @Override
    public String toString() {
        return "ID: " + idFacultad + " - " + nombre_facultad;
    }
}
