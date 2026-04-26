

//Monitor del depósito de cafés


public class Deposito {

    private final String[] cafes;
    private int cantidad;

    public Deposito(int capacidadMaxima) {
        this.cafes = new String[capacidadMaxima];
        this.cantidad = 0;
    }



    public synchronized void depositar(String cafe) throws InterruptedException {
        while (cantidad == cafes.length) {
            System.out.println("  [Cafetera] Depósito lleno ("
                    + cantidad + "/" + cafes.length + "). Esperando...");
            wait();
        }

        cafes[cantidad] = cafe;
        cantidad++;

        System.out.println("  Cafetera prepara y deposita " + cafe
                + ". En depósito: " + cantidad);
        notifyAll();
    }


    public synchronized String retirar(String nombreProfesor) throws InterruptedException {
        while (cantidad == 0) {
            System.out.println("  [" + nombreProfesor + "] Depósito vacío. Esperando...");
            wait();
        }

        cantidad--;
        String cafe = cafes[cantidad];
        cafes[cantidad] = null;

        System.out.println("  " + nombreProfesor + " retira " + cafe
                + ". En depósito: " + cantidad);
        notifyAll();
        return cafe;
    }

    public synchronized int getTamanio() {
        return cantidad;
    }














}
