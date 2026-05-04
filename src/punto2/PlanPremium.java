package punto2;

public class PlanPremium extends Suscripcion {
        private double cargoFijoExtra;

        public PlanPremium(String email, int nro, double base, double extra) {
            super(email, nro, base);
            this.cargoFijoExtra = extra;
        }
        @Override
        public double calcularCostoMensual() {
            return costoBase + cargoFijoExtra;
        }
}

