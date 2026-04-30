import java.util.*;

// SECCIÓN 5: Clases de Ordenamiento
class Empleado implements Comparable<Empleado> {
    private String nombre; private int edad;
    public Empleado(String n, int e) { this.nombre = n; this.edad = e; }
    public String getNombre() { return nombre; }
    
    @Override public int compareTo(Empleado otro) {
        return Integer.compare(this.edad, otro.edad);
    }
    @Override public String toString() { return nombre + " (" + edad + ")"; }
}

class ComparadorPorNombre implements Comparator<Empleado> {
    @Override public int compare(Empleado e1, Empleado e2) {
        return e1.getNombre().compareToIgnoreCase(e2.getNombre());
    }
}

public class GuiaColecciones {
    public static void main(String[] args) {
        System.out.println("--- SECCIÓN 1: MATRICES ---");
        int[] numeros = new int[5];
        numeros[0] = 1; numeros[1] = 2; numeros[2] = 3; numeros[3] = 4; numeros[4] = 5;
        numeros[2] = 99;
        System.out.println("Último elemento: " + numeros[numeros.length - 1]);
        
        String[] desordenados = {"Pera", "Zanahoria", "Manzana"};
        Arrays.sort(desordenados);
        System.out.println("Posición Manzana: " + Arrays.binarySearch(desordenados, "Manzana"));

        System.out.println("\n--- SECCIÓN 2: LISTAS ---");
        ArrayList<String> lista = new ArrayList<>();
        lista.add("A"); lista.add("B"); lista.add("C");
        lista.set(1, "B2");
        System.out.println("Primero: " + lista.get(0));
        lista.remove(lista.size() - 1);

        List<String> inmutable = List.of("Dato1", "Dato2");
        try { inmutable.add("Dato3"); } 
        catch (UnsupportedOperationException e) { System.out.println("No se puede modificar Inmutable."); }
        
        LinkedList<String> mutable = new LinkedList<>(inmutable);
        mutable.add(1, "Medio");

        System.out.println("\n--- SECCIÓN 3: SETS Y DEQUE ---");
        HashSet<Integer> set = new HashSet<>();
        set.add(10); set.add(10); set.add(10);
        System.out.println("Tamaño set: " + set.size() + " | ¿Contiene 10?: " + set.contains(10));
        set.remove(10);
        System.out.println("Set final: " + set);
        
        ArrayDeque<String> cola = new ArrayDeque<>();
        cola.addFirst("A"); cola.addLast("B");
        cola.removeFirst(); cola.removeLast();

        System.out.println("\n--- SECCIÓN 4: MAPAS ---");
        HashMap<Integer, String> hash = new HashMap<>();
        hash.put(1, "Lisandro");
        System.out.println("ID 1: " + hash.get(1));
        hash.replace(1, "Lisandro Actualizado");
        hash.remove(1);

        TreeMap<Integer, String> tree = new TreeMap<>();
        tree.put(50, "Zeta"); tree.put(10, "Alfa");
        for (Integer k : tree.keySet()) System.out.println("Clave TreeMap: " + k);

        System.out.println("\n--- SECCIÓN 5: ORDENAMIENTO ---");
        List<Empleado> emp = new ArrayList<>();
        emp.add(new Empleado("Zack", 50)); emp.add(new Empleado("Ana", 20));
        
        Collections.sort(emp);
        System.out.println("Orden Natural (Edad): " + emp);
        Collections.sort(emp, new ComparadorPorNombre());
        System.out.println("Orden Personalizado (Nombre): " + emp);
    }
}