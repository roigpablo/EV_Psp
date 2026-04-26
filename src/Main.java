/*
 * Distribución de consumo:
 *   · Ana  → 7 cafés
 *   · Luis → 7 cafés
 *   · Marta→ 6 cafés
 *   TOTAL  → 20 cafés
 */
public class Main {

    public static void main(String[] args) throws InterruptedException {

        // ── Parámetros de configuración ──────────────────────────────────────
        final int CAPACIDAD_DEPOSITO   = 5;   // Máximo de cafés en el depósito
        final int TOTAL_CAFES          = 20;  // Cafés que producirá la cafetera

        final int TIEMPO_PREPARACION    = 300; // tiempo en ms que tarda en preparar un café
        final int TIEMPO_BEBER_SUSANA   = 500;
        final int TIEMPO_BEBER_JORGE    = 400;  // tiempo que tardan en beber los profesores
        final int TIEMPO_BEBER_JAVIER   = 600;

        //Monitor
        Deposito deposito = new Deposito(CAPACIDAD_DEPOSITO);

        //Hilos productor/consumidor
        Thread hiloC = new Thread(
                new Cafetera(deposito, TOTAL_CAFES, TIEMPO_PREPARACION),
                "Cafetera");

        Thread hiloSusana = new Thread(
                new Profesor("Susana",   deposito, 7, TIEMPO_BEBER_SUSANA),
                "Profesora-Susana");

        Thread hiloJorge = new Thread(
                new Profesor("Jorge",  deposito, 7, TIEMPO_BEBER_JORGE),
                "Profesor-Jorge");

        Thread hiloJavier = new Thread(
                new Profesor("Javier", deposito, 6, TIEMPO_BEBER_JAVIER),
                "Profesor-Javier");

        //Inicio de todos los hilos
        System.out.println("=== CAFETERÍA ABIERTA ===\n");
        hiloC.start();
        hiloSusana.start();
        hiloJorge.start();
        hiloJavier.start();

        //Esperar a que TODOS los hilos terminen (join)
        hiloC.join();
        hiloSusana.join();
        hiloJorge.join();
        hiloJavier.join();

        System.out.println("\n=== CAFETERÍA CERRADA — Simulación completada correctamente ===");
    }
}