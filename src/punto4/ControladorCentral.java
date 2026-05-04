package punto4;

    import java.util.ArrayList;
import java.util.List;

public class ControladorCentral {
        public static void main(String[] args) {
            List<Object> dispositivos = new ArrayList<>();
            dispositivos.add(new CamaraSeguridad());
            dispositivos.add(new Termostato());
            dispositivos.add(new SmartPhone());

            System.out.println("--- Iniciando sincronización de red ---");
            for (Object d : dispositivos) {
                if (d instanceof Conectividad) {
                    ((Conectividad) d).conectarWiFi();
                } else {
                    System.out.println("Dispositivo sin WiFi detectado.");
                }
            }
        }
}
