import java.io.*;
import java.util.ArrayList;

public class Main {
            public static void main(String[] args) {
                ArrayList<Alumno> alumnosDePrueba = new ArrayList<>();
                alumnosDePrueba.add(new Alumno("Ana Lopez", 8.5));
                alumnosDePrueba.add(new Alumno("Pedro Marmol", 4.2));
                alumnosDePrueba.add(new Alumno("Marta Sanchez", 9.8));
                alumnosDePrueba.add(new Alumno("Juan Perez", 5.0));

                try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("alumnos.dat"))) {
                    oos.writeObject(alumnosDePrueba);
                    System.out.println("Archivo 'alumnos.dat' creado con 4 alumnos.");
                    System.out.println(alumnosDePrueba);

                } catch (IOException e) {
                    System.out.println("Error al crear el archivo: " + e.getMessage());
                }
            }
}