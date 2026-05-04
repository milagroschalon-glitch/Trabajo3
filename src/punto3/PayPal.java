package punto3;

public class PayPal implements MetodoPago {

        @Override
        public void procesarPago(double monto) {

            System.out.println("Redirigiendo a PayPal para pagar $" + monto);
        }
}


