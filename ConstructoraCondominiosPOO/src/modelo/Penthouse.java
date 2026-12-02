package modelo;

public class Penthouse extends UnidadInmobiliaria {
    public Penthouse(String codigo, int torre, int piso, double areaTechada, double areaLibre,
                     int dormitorios, String vista, double precioBaseM2) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBaseM2);
    }

    @Override
    public double calcularPrecioFinal() {
        double base = (areaTechada * precioBaseM2) + (areaLibre * precioBaseM2 * 0.60);
        double recargoVista = vista.equalsIgnoreCase("Exterior") ? 0.12 : 0.05;
        return base * (1.0 + recargoVista + 0.08);
    }

    @Override
    public String getTipo() { return "Penthouse"; }
}
