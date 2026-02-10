package Utilidades;

import java.util.ArrayList;

public class Universidad {

    private String nombre;
    private ArrayList<Curso> cursos;
    private ArrayList<Profesor> profesores;
    private ArrayList<Estudiante> estudiantes;
    private ArrayList<Estudiante> admitidos = new ArrayList<>();
    private ArrayList<Facultad> facultades = new ArrayList<>();

    public Universidad(String nombre) {
        this.nombre = nombre;
        this.cursos = new ArrayList<>();
        this.profesores = new ArrayList<>();
        this.estudiantes = new ArrayList<>();
    }

    public Universidad() {
        this.nombre = "Universidad Papus";
        this.cursos = new ArrayList<>();
        this.profesores = new ArrayList<>();
        this.estudiantes = new ArrayList<>();
    }

    public void agregarAdmitido(Estudiante estudiante) {
        if (buscarAdmitido(estudiante.getId()) == null) {
            admitidos.add(estudiante);
        }
    }

    public int obtenerProximoIdEstudiante() {
        int maxId = 0;
        for (Estudiante e : estudiantes) {
            if (e.getId() > maxId) {
                maxId = e.getId();
            }
        }
        return maxId + 1;
    }

    public int obtenerProximoIdAdmitido() {
        int maxId = 0;
        for (Estudiante e : admitidos) {
            if (e.getId() > maxId) {
                maxId = e.getId();
            }
        }
        return maxId + 1;
    }

    public void convertirAdmitidoAEstudiante(int id) {
        Estudiante admitido = buscarAdmitido(id);
        if (admitido != null) {
            estudiantes.add(admitido);
            admitidos.remove(admitido);
        }
    }

    public Estudiante buscarAdmitido(int id) {
        for (Estudiante e : admitidos) {
            if (e.getId() == id) {
                return e;
            }
        }
        return null;
    }

    public ArrayList<Estudiante> getAdmitidos() {
        return admitidos;
    }

    public void eliminarAdmitido(int id) {
        admitidos.removeIf(e -> e.getId() == id);
    }

    public int obtenerProximoIdCurso() {
        int maxId = 0;
        for (Curso curso : cursos) {
            if (curso.getCodigo() > maxId) {
                maxId = curso.getCodigo();
            }
        }
        return maxId + 1;
    }

    // metodos para Cursos
    public void agregarCurso(Curso curso) {
        // Evita duplicados por ID
        if (buscarCurso(curso.getCodigo()) == null) {
            cursos.add(curso);
        }
    }

    public void eliminarCurso(int id) {
        cursos.removeIf(c -> c.getCodigo() == id);
    }

    public Curso buscarCurso(int id) {
        for (Curso curso : cursos) {
            if (curso.getCodigo() == id) {
                return curso;
            }
        }
        return null;
    }

    public int obtenerProximoIdProfesor() {
        int maxId = 0;
        for (Profesor p : profesores) {
            if (p.getId() > maxId) {
                maxId = p.getId();
            }
        }
        return maxId + 1;
    }

    // metodos para Profesores
    public void agregarProfesor(Profesor profesor) {
        if (buscarProfesor(profesor.getId()) == null) {
            profesores.add(profesor);
        }
    }

    public void eliminarProfesor(int id) {
        profesores.removeIf(p -> p.getId() == id);
    }

    public Profesor buscarProfesor(int id) {
        for (Profesor p : profesores) {
            if (p.getId() == id) {
                return p;
            }
        }
        return null;
    }

    // metodos para Estudiantes
    public void agregarEstudiante(Estudiante estudiante) {
        if (buscarEstudiante(estudiante.getId()) == null) {
            estudiantes.add(estudiante);
        }
    }

    public void eliminarEstudiante(int id) {
        estudiantes.removeIf(e -> e.getId() == id);
    }

    public Estudiante buscarEstudiante(int id) {
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getId() == id) {
                return estudiante;
            }
        }
        return null;
    }

    // metodos de estadísticas
    public int getTotalCursos() {
        return cursos.size();
    }

    public int getTotalProfesores() {
        return profesores.size();
    }

    public int getTotalEstudiantes() {
        return estudiantes.size();
    }

    public int getCursosConProfesor() {
        int contador = 0;
        for (Curso curso : cursos) {
            if (curso.getProfesor() != null) {
                contador++;
            }
        }
        return contador;
    }

    public void agregarFacultad(Facultad facultad) {
        if (buscarFacultad(facultad.getIdFacultad()) == null) {
            facultades.add(facultad);
        }
    }

    public Facultad buscarFacultad(int id) {
        for (Facultad f : facultades) {
            if (f.getIdFacultad() == id) {
                return f;
            }
        }
        return null;
    }

    public void eliminarFacultad(int id) {
        facultades.removeIf(f -> f.getIdFacultad() == id);
    }

    public int obtenerProximoIdFacultad() {
        int maxId = 0;
        for (Facultad f : facultades) {
            if (f.getIdFacultad() > maxId) { // ✅ getIdFacultad()
                maxId = f.getIdFacultad();
            }
        }
        return maxId + 1;
    }

    public ArrayList<Facultad> getFacultades() {
        return facultades;
    }

    public String getEstadisticas() {
        String stats = "Estadísticas de " + nombre + "\n";
        stats += "Total Cursos: " + getTotalCursos() + "\n";
        stats += "Total Profesores: " + getTotalProfesores() + "\n";
        stats += "Total Estudiantes: " + getTotalEstudiantes() + "\n";
        stats += "Cursos con profesor asignado: " + getCursosConProfesor();
        return stats;
    }

    public ArrayList<Curso> getCursos() {
        return cursos;
    }

    public ArrayList<Profesor> getProfesores() {
        return profesores;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCursos(ArrayList<Curso> cursos) {
        this.cursos = cursos;
    }

    public void setProfesores(ArrayList<Profesor> profesores) {
        this.profesores = profesores;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public void setFacultades(ArrayList<Facultad> facultades) {
        this.facultades = facultades;
    }

}
