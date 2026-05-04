package punto2;

public abstract class Suscripcion {

        protected String email;
        protected int numeroCliente;
        protected double costoBase;

        public Suscripcion(String email, int numeroCliente, double costoBase) {
            this.email = email;
            this.numeroCliente = numeroCliente;
            this.costoBase = costoBase;
        }

        public abstract double calcularCostoMensual( );
}



