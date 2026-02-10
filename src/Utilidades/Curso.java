package Utilidades;

import java.util.ArrayList;

public class Curso {

    private int codigo;
    private String nombre;
    private int creditos;
    private Profesor profesor; // agregacion profesor existe independientemente
    private Facultad facultad;
    private ArrayList<Clase> clases; // composicion clases no existen sin el curso
    private ArrayList<Estudiante> estudiantes;
    private int cupoMaximo;

    public Curso(int codigo, String nombre, int creditos, int cupoMaximo) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.creditos = creditos;
        this.cupoMaximo = cupoMaximo;
        this.clases = new ArrayList<>();
        this.estudiantes = new ArrayList<>();

    }

    // metodo para asignar profesor por agregacion
    public void asignarProfesor(Profesor profesor) {
        this.profesor = profesor;
    }

    // metodo para agregar clase por composicion
    public void agregarClase(String dia, String horario, String aula) {
        Clase nuevaClase = new Clase(dia, horario, aula);
        clases.add(nuevaClase);
    }

    // metodo para eliminar una clase
    public void eliminarClase(int indice) {
        if (indice >= 0 && indice < clases.size()) {
            clases.remove(indice);
        }
    }

    // metodo para inscribir estudiante
    public void inscribirEstudiante(Estudiante estudiante) {
        if (estudiantes.size() < cupoMaximo) {
            if (buscarEstudiante(estudiante.getId()) == null) {
                estudiantes.add(estudiante);
            }
        }
    }

    // metodo para retirar estudiante
    public void retirarEstudiante(int idEstudiante) {
        estudiantes.removeIf(e -> e.getId() == idEstudiante);
    }

    // buscar estudiante por ID
    public Estudiante buscarEstudiante(int id) {
        for (Estudiante e : estudiantes) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    // verificar si hay cupos disponibles
    public int verificarCupos() {
        if (estudiantes.size() < cupoMaximo) {
            return 1; // Hay cupos
        }
        return 0; // No hay cupos
    }

    //  obtener informacion completa del curso
    public String getInfoCompleta() {
        String info = "Codigo: " + codigo + "\n";
        info += "Nombre: " + nombre + "\n";
        info += "Creditos: " + creditos + "\n";
        info += "Profesor: " + (profesor != null ? profesor.getNombre() : "Sin asignar") + "\n";
        info += "Facultad: " + (facultad != null ? facultad.getNombre_facultad() : "Sin asignar") + "\n";
        info += "Estudiantes inscritos: " + estudiantes.size() + "/" + cupoMaximo + "\n";
        info += "Clases programadas: " + clases.size();
        return info;
    }

    public Facultad getFacultad() {
        return facultad;
    }

    // Getters
    public void setFacultad(Facultad facultad) {
        this.facultad = facultad;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCreditos() {
        return creditos;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public ArrayList<Clase> getClases() {
        return clases;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public int getCuposDisponibles() {
        return cupoMaximo - estudiantes.size();
    }

    public int getNumeroEstudiantes() {
        return estudiantes.size();
    }

    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }

    @Override
    public String toString() {
        return codigo + " - " + nombre;
    }
}
