// SECCIÓN 3 y 4: Herencia, Clases Abstractas e Interfaces
interface Exportable { void exportar(); }
interface Auditable { void registrarAuditoria(); }

abstract class Documento {
    abstract void procesar();
}

class Factura extends Documento implements Exportable, Auditable {
    @Override void procesar() { System.out.println("Procesando Factura..."); }
    
    // Sobrecarga de método en clase hija
    void procesar(boolean esUrgente) { System.out.println("Procesando Factura ¿Urgente?: " + esUrgente); }
    
    @Override public void exportar() { System.out.println("Factura Exportada."); }
    @Override public void registrarAuditoria() { System.out.println("Factura Auditada."); }
}

class Recibo extends Documento {
    @Override void procesar() { System.out.println("Procesando Recibo..."); }
}

// SECCIÓN 1: Clases, Encapsulación y Documentación
/**
 * Clase SistemaGestor: Administra parámetros globales. (Comentario Javadoc)
 */
class SistemaGestor {
    public static final int MAX_CONEXIONES = 10;

    public void inicializarSistema() {
        int intentosDeConexion = 0; // Variable local de intentos
        /*
         * Bloque de configuración inicial.
         * Verificación de puertos y carga de parámetros.
         */
        boolean configuracionCargada = true;
    }

    public void mostrarLimite() {
        System.out.println("MAX_CONEXIONES: " + MAX_CONEXIONES);
        // Pertenece a la clase por ser 'static' y no puede reasignarse por ser 'final'.
    }
}

class CuentaBancariaPOO {
    private String numeroCuenta;
    private double saldo;

    public CuentaBancariaPOO(String numeroCuenta, double saldoInicial) {
        this.numeroCuenta = numeroCuenta;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto > 0) saldo += monto;
        else System.out.println("Error: No se permiten montos negativos.");
    }
    public double getSaldo() { return saldo; }
}

// SECCIÓN 2: Métodos y Constructores
class Reporte {
    public void generarEncabezado() { System.out.println("=== REPORTE ==="); }
    public String obtenerCuerpo() { return "Cuerpo del reporte."; }
    public void procesarSecciones(String... secciones) {
        for (String s : secciones) System.out.println("- " + s);
    }
}

class Usuario {
    private String nombre; private int edad; private String correo; private int telefono;
    
    public Usuario() { this.nombre = "Invitado"; this.edad = 18; }
    public Usuario(String nombre) { this.nombre = nombre; this.edad = 18; }
    public Usuario(String nombre, int edad) { this.nombre = nombre; this.edad = edad; }
    
    public void actualizarPerfil(String correo) { this.correo = correo; }
    public void actualizarPerfil(String correo, int telefono) { this.correo = correo; this.telefono = telefono; }
}

public class GuiaFundamentosPOO {
    public static void enviarAImpresion(Exportable documento) {
        documento.exportar();
    }

    public static void main(String[] args) {
        new SistemaGestor().mostrarLimite();
        
        Reporte rep = new Reporte();
        rep.generarEncabezado();
        rep.procesarSecciones("Sec1", "Sec2", "Sec3");
        rep.procesarSecciones(); // Sin argumentos
        
        Documento doc1 = new Factura();
        Documento doc2 = new Recibo();
        doc1.procesar();
        doc2.procesar();
        
        Factura fac = new Factura();
        fac.procesar(true);
        enviarAImpresion(fac);
    }
}