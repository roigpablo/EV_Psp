
public class Profesor implements Runnable {

    private final String nombre;
    private final Deposito deposito;
    private final int cafesAConsumid;
    private final int tiempoBeberMs;

    public Profesor(String nombre, Deposito deposito, int cafesAConsumid, int tiempoBeberMs) {
        this.nombre = nombre;
        this.deposito = deposito;
        this.cafesAConsumid = cafesAConsumid;
        this.tiempoBeberMs = tiempoBeberMs;
    }

    @Override
    public void run() {

        System.out.println(">>> Profesor " + nombre + " llega. Tomará " + cafesAConsumid + " cafés.");

        try {

            for (int i = 0; i < cafesAConsumid; i++) {

                String cafe = deposito.retirar("Profesor " + nombre);

                System.out.println("  [Profesor " + nombre + "] Bebiendo " + cafe + "...");
                Thread.sleep(tiempoBeberMs);
            }

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("  [Profesor " + nombre + "] Interrumpido inesperadamente.");
        }

        System.out.println(">>> Profesor " + nombre + " ha terminado sus cafés. ¡Hasta mañana!");
    }
}
 