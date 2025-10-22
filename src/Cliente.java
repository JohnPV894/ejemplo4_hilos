public class Cliente extends Thread {

    private String nombreCliente;
    private int duracionOperacion; // duración en segundos

    public Cliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
        // Duración aleatoria
        this.duracionOperacion = (int) (Math.random() * 5) + 5;
    }

    @Override
    public void run() {
        System.out.println("\ncliente :" + nombreCliente + " está utilizando el cajero.\n");
        try {
            Thread.sleep(duracionOperacion * 1000);
        } catch (InterruptedException e) {
            System.out.println("cliente :" + nombreCliente + " fue interrumpido.");
        }
        System.out.println("cliente :" + nombreCliente + " termino, duración: " + duracionOperacion + " segundos.");
    }

    public String getNombreCliente() {
        return nombreCliente;
    }
}
