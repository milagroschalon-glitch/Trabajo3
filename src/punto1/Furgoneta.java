package punto1;

public class Furgoneta  extends Vehiculo {
        private double capacidadCarga;

        public Furgoneta(String marca, String modelo, double tarifaBase, double capacidadCarga) {
            super(marca, modelo, tarifaBase);
            this.capacidadCarga = capacidadCarga;
        }

        @Override
        public void imprimirInformacion() {
            System.out.println("tipo de vehiculo: Furgoneta");
            System.out.println("Detalles: " + marca + " " + modelo + " | precio: $" + tarifaBase + " | carga: " + capacidadCarga + "kg");
            System.out.println("-----------------------------------");
        }
    }
