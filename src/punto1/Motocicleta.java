package punto1;

public class Motocicleta extends Vehiculo {
    private int cilindrada;

    public Motocicleta(String marca, String modelo, double tarifaBase, int cilindrada) {
        super(marca, modelo, tarifaBase);
        this.cilindrada = cilindrada;
    }

    @Override
    public void imprimirInformacion() {
        System.out.println("tipo de vehiculo: Motocicleta");
        System.out.println("Detalles: " + marca + " " + modelo + " | precio: $" + tarifaBase + " | Cilindrada: " + cilindrada + "cc");
        System.out.println("-----------------------------------");
    }
}

