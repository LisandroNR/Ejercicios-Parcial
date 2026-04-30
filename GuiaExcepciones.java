import java.io.*;

// SECCIÓN 3: Excepciones Personalizadas
class SaldoInsuficienteException extends Exception {
    public SaldoInsuficienteException(String msg) { super(msg); }
}

class ProductoInvalidoException extends RuntimeException {
    public ProductoInvalidoException(String msg) { super(msg); }
}

class CuentaBancariaEx {
    // Corrección 3.1: Se agrega el atributo saldo
    private double saldo = 1000; 
    
    public void retirar(double monto) throws SaldoInsuficienteException {
        // Corrección 3.1: Se compara contra el saldo real
        if (monto > saldo) throw new SaldoInsuficienteException("Error: Saldo insuficiente.");
        saldo -= monto;
    }
}

class Producto {
    public Producto(double precio) {
        if (precio <= 0) throw new ProductoInvalidoException("El precio debe ser mayor a cero.");
    }
}

public class GuiaExcepciones {
    
    // Corrección 1.2: Método separado para simular la división por cero
    public static void simularDivisionPorCero() {
        int num = 10 / 0;
    }

    // SECCIÓN 2: Fallar Rápido
    public static void registrarUsuario(String nombre, int edad) {
        if (nombre == null || nombre.isBlank() || edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
    }

    public static void main(String[] args) {
        System.out.println("--- SECCIÓN 1: TRY, CATCH, FINALLY Y MULTI-CATCH ---");
        
        try {
            Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("Mensaje: " + e.getMessage());
            System.out.println("Clase: " + e.getClass().getName());
        }

        try {
            simularDivisionPorCero(); // Corrección 1.2: Se llama al método
        } catch (ArithmeticException e) {
            System.out.println("Error de división.");
        } finally {
            System.out.println("Limpieza final");
        }

        try {
            String textoRecibido = "0"; // Simulando un String recibido
            int num2 = Integer.parseInt(textoRecibido);
            int res = 100 / num2;
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error de cálculo o conversión");
        }

        System.out.println("\n--- SECCIÓN 2: VALIDACIONES ---");
        try {
            registrarUsuario("UsuarioPrueba", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Captura específica: " + e.getMessage());
        }

        System.out.println("\n--- SECCIÓN 3: CHECKED Y UNCHECKED ---");
        try {
            new CuentaBancariaEx().retirar(2000);
        } catch (SaldoInsuficienteException e) {
            System.out.println(e.getMessage());
        }
        
        // Falla en tiempo de ejecución demostrando que es unchecked
        try {
            new Producto(-10);
        } catch (ProductoInvalidoException e) {
            System.out.println("Excepción Runtime: " + e.getMessage());
        }

        System.out.println("\n--- SECCIÓN 4: TRY-WITH-RESOURCES ---");
        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
            String linea;
            // Corrección 4.1: Bucle while para leer línea por línea
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Archivo no encontrado o error de E/S.");
        }
    }
}