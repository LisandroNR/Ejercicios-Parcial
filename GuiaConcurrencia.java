// SECCIÓN 1: Creación de hilos
class TareaHilo extends Thread {
    @Override public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(Thread.currentThread().getName() + " - " + i);
        }
    }
}

class TareaRunnable implements Runnable {
    @Override public void run() { System.out.println("Runnable ejecutando..."); }
}

// SECCIÓN 2 y 3: Condiciones de Carrera y Sincronización
class Contador {
    int normal = 0;
    int syncMetodo = 0;
    int syncBloque = 0;

    // Sin control (falla)
    public void incrementarNormal() { normal++; }
    
    // Solución 3.1: Método sincronizado
    public synchronized void incrementarSync() { syncMetodo++; }
    
    // Solución 3.2: Bloque sincronizado
    public void incrementarBloque() {
        synchronized(this) { syncBloque++; }
    }
}

public class GuiaConcurrencia {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- SECCIÓN 1 y 4.1: HILOS Y PRIORIDADES ---");
        TareaHilo h1 = new TareaHilo(); h1.setPriority(1);
        TareaHilo h2 = new TareaHilo(); h2.setPriority(10);
        TareaHilo h3 = new TareaHilo();
        
        h1.start(); h2.start(); h3.start();
        new Thread(new TareaRunnable()).start();
        
        Thread.sleep(1000); // Pausa para ordenar consola

        System.out.println("\n--- SECCIÓN 2 Y 3: CARRERA Y SINCRONIZACIÓN ---");
        Contador cont = new Contador();
        
        Thread t1 = new Thread(() -> { 
            for(int i=0; i<5000; i++) { cont.incrementarNormal(); cont.incrementarSync(); cont.incrementarBloque(); }
        });
        Thread t2 = new Thread(() -> { 
            for(int i=0; i<5000; i++) { cont.incrementarNormal(); cont.incrementarSync(); cont.incrementarBloque(); }
        });
        
        t1.start(); t2.start();
        t1.join(); t2.join();
        
        System.out.println("Sin Sincronizar (Anomalía): " + cont.normal);
        System.out.println("Método Sincronizado (Seguro): " + cont.syncMetodo);
        System.out.println("Bloque Sincronizado (Seguro): " + cont.syncBloque);

        System.out.println("\n--- SECCIÓN 4.2: ESPERA E INTERRUPCIÓN ---");
        Thread hiloLento = new Thread(() -> {
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                System.out.println("HiloLento fue interrumpido exitosamente.");
            }
        });
        
        hiloLento.start();
        hiloLento.interrupt(); 
        hiloLento.join();
        
        System.out.println("Main finalizado.");
    }
}