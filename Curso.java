import java.util.Objects;

public class Curso {

    private String nombre;
    private String docente;

    public Curso() {
    }

    public Curso(String nombre, String docente) {
        this.nombre = nombre;
        this.docente = docente;
    }

    public String getDocente() {
        return docente;
    }

    public String getNombre() {
        return nombre;
    }
    @Override
    public String toString() {
        return "Curso{" + "nombre=" + nombre + ", docente=" + docente + '}';
    }
}
