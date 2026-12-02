package modelo;

public class ClienteMivivienda extends Cliente {
    private static final double TOPE_MIVIVIENDA = 464200.0;
    private static final double BONO_BUEN_PAGADOR = 25700.0;

    public ClienteMivivienda(String dni, String nombres, String apellidos, String estadoCivil,
                             String datosConyuge, String telefono, String correo, double ingreso) {
        super(dni, nombres, apellidos, estadoCivil, datosConyuge, telefono, correo, ingreso);
    }

    @Override
    public String getModalidad() { return "Crédito Mivivienda"; }

    @Override
    public double calcularDescuentoOBono(double precioInmueble) {
        if (precioInmueble <= TOPE_MIVIVIENDA) {
            return BONO_BUEN_PAGADOR;
        }
        return 0.0;
    }

    @Override
    public double getPorcentajeCuotaInicialMinima() { return 0.075; }
}
