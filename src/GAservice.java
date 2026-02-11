import java.util.ArrayList;
public class GAservice {
    public void analizarAlumnos(ArrayList<Alumno> lista) {
        if (lista.isEmpty()) return;

        // 1. Mostrar todos
        System.out.println("--- Lista de Alumnos ---");
        for (Alumno a : lista) System.out.println(a);

        // 2. Filtrar aprobados (nota >= 5)
        System.out.println("\n--- Aprobados ---");
        for (Alumno a : lista) {
            if (a.nota >= 5) System.out.println(a.nombre);
        }

        // 3. Buscar al mejor (El "King" de la clase)
        Alumno mejor = lista.get(0);
        for (Alumno a : lista) {
            if (a.nota > mejor.nota) mejor = a;
        }
        System.out.println("\nEl mejor es: " + mejor.nombre + " con un " + mejor.nota);

        // 4. Ordenar (Truco de magia de Java)
        lista.sort((a1, a2) -> Double.compare(a2.nota, a1.nota));
        System.out.println("\n--- Ranking (Mayor a Menor) ---");
        for (Alumno a : lista) System.out.println(a);
    }
}
