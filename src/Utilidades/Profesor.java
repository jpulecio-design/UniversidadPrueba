package Utilidades;

public class Profesor {

    private Facultad facultad;
    private String nombre;
    private String especialidad;
    private int id;

    public Profesor(Facultad facultad, String nombre, String especialidad, int id) {
        this.facultad = facultad;
        this.nombre = nombre;
        this.especialidad = especialidad;
        this.id = id;
    }

    public Profesor() {

    }

    public Profesor(int id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;

    }

    public Facultad getFacultad() {
        return facultad;
    }

    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getInfo() {
        return "ID: " + id + " - " + nombre + " (" + especialidad + "" + "Facultad " + getFacultad();
    }

    @Override
    public String toString() {
        return nombre + " - " + especialidad;
    }
}
