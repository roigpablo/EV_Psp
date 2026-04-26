public class Cafetera implements Runnable {

    private final Deposito deposito;
    private final int totalCafes;
    private final int tiempoPreparacionMs;


    public Cafetera(Deposito deposito, int totalCafes, int tiempoPreparacionMs) {
        this.deposito = deposito;
        this.totalCafes = totalCafes;
        this.tiempoPreparacionMs = tiempoPreparacionMs;
    }

    @Override
    public void run() {
        System.out.println(">>> Cafetera arranca. Producirá " + totalCafes + " cafés.");
        try {
            for (int i = 1; i <= totalCafes; i++) {
                System.out.println("  [Cafetera] Preparando Cafe-" + i + "...");
                Thread.sleep(tiempoPreparacionMs);

                deposito.depositar("Cafe-" + i);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("  [Cafetera] Interrumpida inesperadamente.");
        }
        System.out.println(">>> Cafetera ha terminado de producir todos los cafés.");
    }
}
