import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class GAservice {

    public void mostrarNotas(List<Alumno> alumnos) {
        alumnos.forEach(a ->
                System.out.println(a.getNombre() + " - Nota: " + a.getNota()));
    }

    public List<Alumno> ordenarPorNota(List<Alumno> alumnos) {
        return alumnos.stream()
                .sorted(Comparator.comparingDouble(Alumno::getNota).reversed())
                .collect(Collectors.toList());
    }

    public List<Alumno> obtenerAprobados(List<Alumno> alumnos) {
        return alumnos.stream()
                .filter(a -> a.getNota() >= 5)
                .collect(Collectors.toList());
    }

    public Alumno mejorAlumno(List<Alumno> alumnos) {
        return alumnos.stream()
                .max(Comparator.comparingDouble(Alumno::getNota))
                .orElse(null);
    }
}

