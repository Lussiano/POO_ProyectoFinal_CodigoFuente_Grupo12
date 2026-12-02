package modelo;

public class TorreObra {
    private int numeroTorre;
    private double pctEstructuras;
    private double pctAlbanileria;
    private double pctInstalaciones;
    private double pctAcabados;

    public TorreObra(int numeroTorre) {
        this.numeroTorre = numeroTorre;
    }

    public void actualizarAvance(double est, double alb, double inst, double acab) {
        this.pctEstructuras = est;
        this.pctAlbanileria = alb;
        this.pctInstalaciones = inst;
        this.pctAcabados = acab;
    }

    public double calcularAvancePonderado() {
        return (pctEstructuras * 0.35) + (pctAlbanileria * 0.25) +
               (pctInstalaciones * 0.20) + (pctAcabados * 0.20);
    }

    public int getNumeroTorre() { return numeroTorre; }
}
