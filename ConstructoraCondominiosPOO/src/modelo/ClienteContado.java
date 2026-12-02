package modelo;

public class ClienteContado extends Cliente {
    public ClienteContado(String dni, String nombres, String apellidos, String estadoCivil,
                          String datosConyuge, String telefono, String correo, double ingreso) {
        super(dni, nombres, apellidos, estadoCivil, datosConyuge, telefono, correo, ingreso);
    }

    @Override
    public String getModalidad() { return "Contado"; }

    @Override
    public double calcularDescuentoOBono(double precioInmueble) {
        return precioInmueble * 0.08;
    }

    @Override
    public double getPorcentajeCuotaInicialMinima() { return 0.30; }
}
