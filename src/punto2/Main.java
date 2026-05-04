package punto2;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
            // Creamos la lista de suscripciones (usando Polimorfismo)
            List<Suscripcion> listaSuscripciones = new ArrayList<>();

            listaSuscripciones.add(new PlanBasico("pablochalon@mail.com", 1001, 10000.0));
            listaSuscripciones.add(new PlanFamiliar("claudiaisabel@gmail.com", 1002, 8000.0, 3, 150.0));
            listaSuscripciones.add(new PlanPremium("milagroschalon@gmail.com", 1003, 12000.0, 5000.0));

            double ingresosTotales = 0;

            System.out.println("-Reporte Mensual -");

            for (Suscripcion s : listaSuscripciones) {
                double costoIndividual = s.calcularCostoMensual();
                ingresosTotales += costoIndividual;

                System.out.println("Cliente: " + s.numeroCliente + " | Plan: " + s.getClass().getSimpleName() + " | Costo: $" + costoIndividual);
            }

            System.out.println("------------------");
            System.out.println("ganancias de la empresa: $" + ingresosTotales);
        }
}
