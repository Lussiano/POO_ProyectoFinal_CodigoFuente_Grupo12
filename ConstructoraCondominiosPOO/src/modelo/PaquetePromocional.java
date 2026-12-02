package modelo;

public class PaquetePromocional {
    private String codigo;
    private String nombre;
    private Adicional[] incluidos;
    private int numIncluidos;
    private double precioPromocionalCerrado;

    public PaquetePromocional(String codigo, String nombre, double precioPromocionalCerrado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precioPromocionalCerrado = precioPromocionalCerrado;
        this.incluidos = new Adicional[10];
        this.numIncluidos = 0;
    }

    public void agregarAdicional(Adicional a) {
        if (numIncluidos < incluidos.length) {
            incluidos[numIncluidos++] = a;
        }
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecioPromocionalCerrado() { return precioPromocionalCerrado; }
    public Adicional[] getIncluidos() { return incluidos; }
    public int getNumIncluidos() { return numIncluidos; }
}
