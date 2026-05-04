package punto3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        double montoAbonar = 15500.50;
        MetodoPago seleccion;

        System.out.println("Seleccione pago: 1-Tarjeta, 2-PayPal, 3-Cripto");
        int opcion = 1;

        if (opcion == 1) {
            seleccion = new TarjetaCredito();
        } else if (opcion == 2) {
            seleccion = new PayPal();
        } else {
            seleccion = new Cripto();
        }

        seleccion.procesarPago(montoAbonar);
    }
}
