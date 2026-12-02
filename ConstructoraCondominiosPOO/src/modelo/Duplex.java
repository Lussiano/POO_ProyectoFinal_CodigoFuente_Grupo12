package modelo;

public class Duplex extends UnidadInmobiliaria {
    public Duplex(String codigo, int torre, int piso, double areaTechada, double areaLibre,
                  int dormitorios, String vista, double precioBaseM2) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBaseM2);
    }

    @Override
    public double calcularPrecioFinal() {
        return (areaTechada * precioBaseM2) + (areaLibre * precioBaseM2 * 0.50);
    }

    @Override
    public String getTipo() { return "Dúplex"; }
}
