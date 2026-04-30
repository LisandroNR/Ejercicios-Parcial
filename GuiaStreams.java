import java.util.*;
import java.util.function.*;
import java.util.stream.*;

// Clase necesaria para el Ejercicio 4.4
class PersonaStream {
    private int dni; 
    private String nombre;
    
    public PersonaStream(int dni, String nombre) { 
        this.dni = dni; 
        this.nombre = nombre; 
    }
    
    public int getDni() { return dni; }
    public String getNombre() { return nombre; }
}

public class GuiaStreams {
    public static void main(String[] args) {
        
        System.out.println("--- SECCIÓN 1: LAMBDAS E INTERFACES ---");
        
        // Ejercicio 1.1: Creación y LLAMADA a los métodos
        Predicate<Integer> esPar = n -> n % 2 == 0;
        System.out.println("¿Es 4 par?: " + esPar.test(4)); // Uso del método test
        
        Function<String, Integer> longitud = s -> s.length();
        System.out.println("Longitud de 'Hola': " + longitud.apply("Hola")); // Uso del método apply
        
        Consumer<Integer> imprimir = n -> System.out.println("Consumer imprime: " + n);
        imprimir.accept(100); // Uso del método accept
        
        Supplier<Double> random = () -> Math.random();
        System.out.println("Número random: " + random.get()); // Uso del método get
        
        // Ejercicio 1.2: Ordenación con Comparator
        List<String> textos = Arrays.asList("LargoTexto", "Corto");
        textos.sort((a, b) -> a.length() - b.length());
        System.out.println("Textos ordenados por longitud: " + textos);
        
        // Ejercicio 1.3: Variantes primitivas y LLAMADA a sus métodos
        ToIntFunction<String> funcPrimitiva = s -> s.length();
        System.out.println("Longitud primitiva de 'Progra': " + funcPrimitiva.applyAsInt("Progra")); // Llamada
        
        IntPredicate predPrimitivo = n -> n > 0;
        System.out.println("¿El número 5 es mayor a 0?: " + predPrimitivo.test(5)); // Llamada


        System.out.println("\n--- SECCIÓN 2: CREACIÓN Y FILTRADO ---");
        
        // Ejercicio 2.1: Creación y Extracción
        long c1 = Stream.of(2, 5, 3, 3, 6, 2, 4)
                        .distinct()
                        .skip(1)
                        .limit(3)
                        .count();
        System.out.println("Conteo de 3 elementos limpios: " + c1);
        
        // Ejercicio 2.2: Filtrado y Procesamiento Intermedio
        Stream.of(1, 4, 5, 2)
              .filter(s -> s > 3)
              .peek(n -> System.out.println("Filtrado por peek: " + n))
              .count();


        System.out.println("\n--- SECCIÓN 3: TRANSFORMACIÓN Y ORDENACIÓN ---");
        
        // Ejercicio 3.1: Transformación con Map
        System.out.println("Nombres en mayúsculas:");
        Stream.of("Juan", "Maria", "Ana")
              .map(s -> s.toUpperCase())
              .forEach(System.out::println);
        
        // Ejercicio 3.2: Map a tipos primitivos
        int sumaLong = Stream.of("Juan", "Maria", "Ana")
                             .mapToInt(s -> s.length())
                             .sum();
        System.out.println("Suma total de letras: " + sumaLong);
        
        // Ejercicio 3.3: Aplanamiento con flatMap
        List<List<String>> agrupados = Arrays.asList(Arrays.asList("Juan", "Maria"), Arrays.asList("Lisandro"));
        long masDe4 = agrupados.stream()
                               .flatMap(l -> l.stream())
                               .filter(n -> n.length() > 4)
                               .count();
        System.out.println("Cantidad de nombres con más de 4 letras: " + masDe4);
        
        // Ejercicio 3.4: Ordenación natural y personalizada
        System.out.println("Orden natural:");
        Stream.of("B", "C", "A").sorted().forEach(System.out::println);
        
        System.out.println("Orden por longitud (Comparator):");
        Stream.of("Aaaaa", "B", "Cc")
              .sorted((a, b) -> a.length() - b.length())
              .forEach(System.out::println);


        System.out.println("\n--- SECCIÓN 4: OPERACIONES FINALES Y OPTIONAL ---");
        
        // Ejercicio 4.1: Comprobaciones lógicas
        System.out.println("Algún número > 5: " + Stream.of(2, 5, 7, 3, 6, 2, 3).anyMatch(n -> n > 5));
        System.out.println("Todos los números > 5: " + Stream.of(2, 5, 7, 3, 6, 2, 3).allMatch(n -> n > 5));
        System.out.println("Ningún número > 5: " + Stream.of(1, 2, 3).noneMatch(n -> n > 5));
        
        // Ejercicio 4.2: Búsqueda y Clase Optional
        Optional<Integer> primerPar = Stream.of(1, 3, 4, 5)
                                            .filter(n -> n % 2 == 0)
                                            .findFirst();
        if (primerPar.isPresent()) {
            System.out.println("Primer número par encontrado: " + primerPar.get());
        }
        
        // Ejercicio 4.3: Reducción
        int sumaReducida = Stream.of(10, 20)
                                 .reduce((a, b) -> a + b)
                                 .get();
        System.out.println("Suma total por reducción: " + sumaReducida);
        
        // Ejercicio 4.4: Reducción a Colección (List y Map)
        List<Integer> coleccionLimpia = Stream.of(1, 1, 2, 3, 3)
                                              .distinct()
                                              .collect(Collectors.toList());
        System.out.println("Lista generada sin duplicados: " + coleccionLimpia);
        
        Map<Integer, String> mapaPersonas = Stream.of(new PersonaStream(123, "Lisandro"), new PersonaStream(456, "Ana"))
                                                  .collect(Collectors.toMap(p -> p.getDni(), p -> p.getNombre()));
        System.out.println("Mapa final generado a partir del Stream: " + mapaPersonas);
    }
}