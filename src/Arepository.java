import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.List;

public class Arepository {

    private String alumno = "alumnos.dat";

    public Arepository(String alumno) {
        this.alumno = alumno;
    }

    public List<Alumno> cargarAlumnos() {
        ArrayList<Alumno> alumnos = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("alumnos.dat"))) {

            // Declaramos el objeto fuera para que sea accesible en la condición si fuera necesario
            Alumno alumnoLeido;

            do {
                alumnoLeido = (Alumno) ois.readObject();
                if (alumnoLeido != null) {
                    alumnos.add(alumnoLeido);
                }
            } while (true); // Seguirá ejecutándose hasta que salte la EOFException

        } catch (IOException e) {
            // Es la forma normal de saber que el archivo terminó con ObjectInputStream
            System.out.println("Fin del fichero alcanzado.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        return alumnos;
    }
}
