package modelo;

public class AsesorInmobiliario extends Empleado {
    public AsesorInmobiliario(String dni, String nombres, String apellidos, String usuario, String password) {
        super(dni, nombres, apellidos, usuario, password);
    }

    @Override
    public String getRol() { return "Asesor Inmobiliario"; }
}
