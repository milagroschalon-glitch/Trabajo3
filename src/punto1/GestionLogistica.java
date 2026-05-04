package punto1;

import java.util.ArrayList;
import java.util.List;

public class GestionLogistica {
    public static void main(String[] args) {
        List<Vehiculo> flota = new ArrayList<>();

        flota.add(new Furgoneta("Renault", "Kangoo", 1050000, 800));
        flota.add(new Motocicleta("Honda", "CB Twister", 500000, 250));
        flota.add(new Furgoneta("Mercedes-Benz", "Sprinter", 2500000, 1500));

        System.out.println("REPORTE DETALLADO DE FLOTA");
        System.out.println("==========================");
        for (Vehiculo v : flota) {
            v.imprimirInformacion();   // Se ejecuta según el tipo :)
        }
    }
}
