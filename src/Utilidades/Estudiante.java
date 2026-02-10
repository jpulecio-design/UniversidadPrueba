package Utilidades;

public class Estudiante {
    private int id;
    private String nombre;
    private String carrera;
    
    public Estudiante(int id, String nombre, String carrera) {
        this.id = id;
        this.nombre = nombre;
        this.carrera = carrera;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public int getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public String getCarrera() {
        return carrera;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    
    public String getInfo() {
        return "ID: " + id + " - " + nombre + " (" + carrera + ")";
    }
    
    @Override
    public String toString() {
        return id + " - " + nombre;
    }
}
