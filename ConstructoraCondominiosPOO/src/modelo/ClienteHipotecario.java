package modelo;

public class ClienteHipotecario extends Cliente {
    public ClienteHipotecario(String dni, String nombres, String apellidos, String estadoCivil,
                              String datosConyuge, String telefono, String correo, double ingreso) {
        super(dni, nombres, apellidos, estadoCivil, datosConyuge, telefono, correo, ingreso);
    }

    @Override
    public String getModalidad() { return "Crédito Hipotecario"; }

    @Override
    public double calcularDescuentoOBono(double precioInmueble) {
        return 0.0;
    }

    @Override
    public double getPorcentajeCuotaInicialMinima() { return 0.10; }
}
