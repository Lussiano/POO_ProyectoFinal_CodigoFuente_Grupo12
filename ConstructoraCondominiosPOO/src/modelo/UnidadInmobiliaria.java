package modelo;

public abstract class UnidadInmobiliaria implements Calculable {
    protected String codigo;
    protected int torre;
    protected int piso;
    protected double areaTechada;
    protected double areaLibre;
    protected int dormitorios;
    protected String vista;
    protected double precioBaseM2;
    protected String estado;

    public UnidadInmobiliaria(String codigo, int torre, int piso, double areaTechada, double areaLibre,
                              int dormitorios, String vista, double precioBaseM2) {
        this.codigo = codigo;
        this.torre = torre;
        this.piso = piso;
        this.areaTechada = areaTechada;
        this.areaLibre = areaLibre;
        this.dormitorios = dormitorios;
        this.vista = vista;
        this.precioBaseM2 = precioBaseM2;
        this.estado = "Disponible";
    }

    public abstract String getTipo();

    public String getCodigo() { return codigo; }
    public int getTorre() { return torre; }
    public int getPiso() { return piso; }
    public double getAreaTechada() { return areaTechada; }
    public double getAreaLibre() { return areaLibre; }
    public int getDormitorios() { return dormitorios; }
    public String getVista() { return vista; }
    public double getPrecioBaseM2() { return precioBaseM2; }
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
}
