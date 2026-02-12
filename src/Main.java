import java.util.List;

public class Main {
    public static void main(String[] args) {
        Arepository repositorio = new Arepository("alumnos.dat");

        List<Alumno> alumnos = repositorio.leerAlumnos();

        if (alumnos.isEmpty()) {
            System.out.println("No hay alumnos");
            return;
        }

        GAservice service = new GAservice(alumnos);

        service.mostrarNotas();
        service.mostrarOrdenadosporNota();
        service.mostrarAprobados();
        service.mostrarMejorAlumno();
    }
}
