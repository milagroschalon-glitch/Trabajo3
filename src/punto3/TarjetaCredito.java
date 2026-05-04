package punto3;

public class TarjetaCredito implements MetodoPago {

        @Override
        public void procesarPago(double monto) {
            System.out.println(" Pagando $" + monto + " con Tarjeta de Crédito.");
            System.out.println("Validando número de tarjeta y procesando cuotas..");
        }
}

