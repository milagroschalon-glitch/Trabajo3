package punto2;

public class PlanFamiliar extends Suscripcion {
    private int perfilesAdicionales;
    private double recargoPorPerfil;

    public PlanFamiliar(String email, int nro, double base, int perfiles, double recargo) {
        super(email, nro, base);
        this.perfilesAdicionales = perfiles;
        this.recargoPorPerfil = recargo;
    }
    @Override
    public double calcularCostoMensual() {
        return costoBase + (perfilesAdicionales * recargoPorPerfil);
    }
}

