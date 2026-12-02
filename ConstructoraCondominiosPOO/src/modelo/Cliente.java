package modelo;

public abstract class Cliente {
    protected String dni;
    protected String nombres;
    protected String apellidos;
    protected String estadoCivil;
    protected String datosConyuge;
    protected String telefono;
    protected String correo;
    protected double ingresoMensualFamiliar;

    public Cliente(String dni, String nombres, String apellidos, String estadoCivil,
                   String datosConyuge, String telefono, String correo, double ingresoMensualFamiliar) {
        this.dni = dni;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.estadoCivil = estadoCivil;
        this.datosConyuge = datosConyuge;
        this.telefono = telefono;
        this.correo = correo;
        this.ingresoMensualFamiliar = ingresoMensualFamiliar;
    }

    public abstract String getModalidad();
    public abstract double calcularDescuentoOBono(double precioInmueble);
    public abstract double getPorcentajeCuotaInicialMinima();

    public String getDni() { return dni; }
    public String getNombreCompleto() { return nombres + " " + apellidos; }
    public double getIngresoMensualFamiliar() { return ingresoMensualFamiliar; }
}
