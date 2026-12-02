package modelo;

public class Proyecto {
    private String codigo;
    private String nombre;
    private String direccion;
    private String distrito;
    private int cantidadTorres;
    private int cantidadPisos;
    private String fechaEntrega;

    private UnidadInmobiliaria[] unidades;
    private int numUnidades;
    private TorreObra[] torresObra;

    public Proyecto(String codigo, String nombre, String direccion, String distrito,
                    int cantidadTorres, int cantidadPisos, String fechaEntrega) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.direccion = direccion;
        this.distrito = distrito;
        this.cantidadTorres = cantidadTorres;
        this.cantidadPisos = cantidadPisos;
        this.fechaEntrega = fechaEntrega;

        this.unidades = new UnidadInmobiliaria[200];
        this.numUnidades = 0;
        this.torresObra = new TorreObra[cantidadTorres];
        for (int i = 0; i < cantidadTorres; i++) {
            torresObra[i] = new TorreObra(i + 1);
        }
    }

    public boolean agregarUnidad(UnidadInmobiliaria u) {
        for (int i = 0; i < numUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(u.getCodigo())) return false;
        }
        if (numUnidades < unidades.length) {
            unidades[numUnidades++] = u;
            return true;
        }
        return false;
    }

    public UnidadInmobiliaria buscarUnidad(String cod) {
        for (int i = 0; i < numUnidades; i++) {
            if (unidades[i].getCodigo().equalsIgnoreCase(cod)) return unidades[i];
        }
        return null;
    }

    public TorreObra getTorreObra(int numTorre) {
        if (numTorre >= 1 && numTorre <= cantidadTorres) {
            return torresObra[numTorre - 1];
        }
        return null;
    }

    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public String getDistrito() { return distrito; }
    public int getCantidadTorres() { return cantidadTorres; }
    public int getCantidadPisos() { return cantidadPisos; }
    public UnidadInmobiliaria[] getUnidades() { return unidades; }
    public int getNumUnidades() { return numUnidades; }
}
