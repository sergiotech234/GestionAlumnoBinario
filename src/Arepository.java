import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.ObjectInputStream;
import java.util.ArrayList;

public class Arepository {
    public ArrayList<Alumno> cargarAlumnos() {
        ArrayList<Alumno> lista = new ArrayList<>();

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("alumnos.dar"))) {
            lista = (ArrayList<Alumno>) ois.readObject();
        }catch(FileNotFoundException e) {
            System.err.println("No se encontro el alumno");
        }catch (Exception e) {
            System.err.println("Error al leer el alumno" +e.getMessage());
        }
        return lista;
    }
}
