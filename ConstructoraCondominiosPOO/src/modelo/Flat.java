package modelo;

public class Flat extends UnidadInmobiliaria {
    public Flat(String codigo, int torre, int piso, double areaTechada, double areaLibre,
                int dormitorios, String vista, double precioBaseM2) {
        super(codigo, torre, piso, areaTechada, areaLibre, dormitorios, vista, precioBaseM2);
    }

    @Override
    public double calcularPrecioFinal() {
        double base = areaTechada * precioBaseM2;
        if (piso >= 5) {
            int pisosExtra = piso - 4;
            base += base * (0.015 * pisosExtra);
        }
        return base;
    }

    @Override
    public String getTipo() { return "Flat"; }
}
