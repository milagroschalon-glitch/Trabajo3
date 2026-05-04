package punto3;

    public class Cripto implements MetodoPago {
        @Override
        public void procesarPago(double monto) {

            System.out.println("Pagando $" + monto + " con Cripto.");
        }

}
