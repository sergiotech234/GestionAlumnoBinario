import java.util.List;

public class Main {

    public static void main(String[] args) {

        Arepository repository = new Arepository("alumnos.dat");
        GAservice service = new GAservice();

        List<Alumno> alumnos = repository.cargarAlumnos();

        System.out.println("=== NOTAS DE ALUMNOS ===");
        service.mostrarNotas(alumnos);

        System.out.println("\n=== ORDENADOS POR NOTA ===");
        service.ordenarPorNota(alumnos)
                .forEach(System.out::println);

        System.out.println("\n=== ALUMNOS APROBADOS ===");
        service.obtenerAprobados(alumnos)
                .forEach(System.out::println);

        System.out.println("\n=== MEJOR ALUMNO ===");
        System.out.println(service.mejorAlumno(alumnos));
    }
}
