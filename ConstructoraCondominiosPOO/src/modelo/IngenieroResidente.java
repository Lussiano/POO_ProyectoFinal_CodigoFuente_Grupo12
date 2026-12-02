package modelo;

public class IngenieroResidente extends Empleado {
    private String codigoCIP;
    private String codigoProyectoCargo;

    public IngenieroResidente(String dni, String nombres, String apellidos, String usuario, String password, String codigoCIP, String codigoProyectoCargo) {
        super(dni, nombres, apellidos, usuario, password);
        this.codigoCIP = codigoCIP;
        this.codigoProyectoCargo = codigoProyectoCargo;
    }

    @Override
    public String getRol() { return "Ingeniero Residente"; }
    public String getCodigoCIP() { return codigoCIP; }
    public String getCodigoProyectoCargo() { return codigoProyectoCargo; }
}
