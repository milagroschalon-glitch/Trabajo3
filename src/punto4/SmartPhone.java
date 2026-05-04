package punto4;

public class SmartPhone {
    public class Smartphone implements Camara, Conectividad {
        @Override
        public void capturarImagen() {
            System.out.println("Smartphone: Tomando una selfie.");
        }
        @Override
        public void conectarWiFi() {
            System.out.println("Smartphone: Conectado al WiFi de la casa.");
        }
    }
}
