package modelo;

public class Adicional {
    private String codigo;
    private String nombre;
    private double precio;
    private int stockDisponible;
    private String codigoProyecto;

    public Adicional(String codigo, String nombre, double precio, int stockDisponible, String codigoProyecto) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stockDisponible = stockDisponible;
        this.codigoProyecto = codigoProyecto;
    }

    public boolean descontarStock(int cant) {
        if (stockDisponible >= cant) {
            stockDisponible -= cant;
            return true;
        }
        return false;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStockDisponible() { return stockDisponible; }
    public String getCodigoProyecto() { return codigoProyecto; }
}
