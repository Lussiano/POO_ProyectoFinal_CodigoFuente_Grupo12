package modelo;

public class CuotaPago {
    private int numeroCuota;
    private double monto;
    private boolean pagada;
    private boolean vencida;
    private double mora;

    public CuotaPago(int numeroCuota, double monto) {
        this.numeroCuota = numeroCuota;
        this.monto = monto;
        this.pagada = false;
        this.vencida = false;
        this.mora = 0.0;
    }

    public void marcarVencida() {
        if (!pagada) {
            this.vencida = true;
            this.mora = this.monto * 0.02;
        }
    }

    public void pagar() {
        this.pagada = true;
        this.vencida = false;
    }

    public int getNumeroCuota() { return numeroCuota; }
    public double getMonto() { return monto; }
    public boolean isPagada() { return pagada; }
    public boolean isVencida() { return vencida; }
    public double getMora() { return mora; }
}
