void main() {
    System.out.println("INICIO DE LA SIMULACIÓN CONCURRENTE DE CAJEROS");


    // lista de cliente pal cajero 1
    Cliente[] clientesCajero1 = {
            new Cliente("John"),
            new Cliente("Joel"),
            new Cliente("Johny"),
            new Cliente("Johana")
    };

    // lista de cliente pal cajero 2
    Cliente[] clientesCajero2 = {
            new Cliente("Robert"),
            new Cliente("Rodrigo"),
            new Cliente("Rosa"),
            new Cliente("Riana")
    };

    // Construir cajeros y asignarles
    Cajero cajero1 = new Cajero("Cajero 1: ABANCA", clientesCajero1);
    Cajero cajero2 = new Cajero("Cajero 2: BANCOLOMBIA" , clientesCajero2);

    // Iniciar cajeros concurrentemente
    cajero1.start();
    cajero2.start();

}
