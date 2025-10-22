public class Cajero extends Thread {

    private String nombreCajero;
    private Cliente[] listaClientes;

    public Cajero(String nombreCajero, Cliente[] listaClientes) {
        this.nombreCajero = nombreCajero;
        this.listaClientes = listaClientes;
    }

    @Override
    public void run() {
        System.out.println("\n"+nombreCajero + "esta listo y atenderá a " + listaClientes.length + " clientes. \n");

        for (Cliente cliente : listaClientes) {
            // arrancar el hilo del cliente
            cliente.start();

            try {
                //Con join vamos a comprobar que el hilo ya termino
                //Asi evitamos atender a mas de un cliente a la vez
                cliente.join();
            } catch (InterruptedException e) {
                System.out.println(nombreCajero + " fue interrumpido mientras esperaba al cliente " + cliente.getNombreCliente());
                System.out.println(e.getStackTrace().toString());
                return;
            }

            System.out.println(nombreCajero + " terminó con " + cliente.getNombreCliente() + " y está libre para el siguiente cliente.");
        }

        System.out.println("\n"+nombreCajero + " ha terminado con todos sus clientes.");
    }

    public String getNombreCajero() {
        return nombreCajero;
    }

    public void setNombreCajero(String nombreCajero) {
        this.nombreCajero = nombreCajero;
    }

    public Cliente[] getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(Cliente[] listaClientes) {
        this.listaClientes = listaClientes;
    }
}
