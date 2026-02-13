import java.io.FileInputStream;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Lector {
    public ArrayList<Alumno> cargarAlumno(String archivo) throws Exception {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            return (ArrayList<Alumno>) ois.readObject();
        }
    }
}
