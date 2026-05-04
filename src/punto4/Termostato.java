package punto4;

public class Termostato implements Conectividad {
        @Override
        public void conectarWiFi() {
            System.out.println("Termostato: Conectado a la red para sincronizar temperatura.");
        }
}
