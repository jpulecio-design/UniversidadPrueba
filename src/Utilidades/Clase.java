package Utilidades;

public class Clase {

    private String dia;
    private String horario;
    private String aula;

    public Clase(String dia, String horario, String aula) {
        this.dia = dia;
        this.horario = horario;
        this.aula = aula;
    }

    public String getDia() {
        return dia;
    }

    public String getHorario() {
        return horario;
    }

    public String getAula() {
        return aula;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public void setAula(String aula) {
        this.aula = aula;
    }

    public String getInfo() {
        return dia + " " + horario + " - Aula: " + aula;
    }

    @Override
    public String toString() {
        return dia + " " + horario + " - Aula: " + aula;
    }
}
