package modelo;

public class Venta {
    private static int contadorContrato = 1000;
    private String numeroContrato;
    private Proyecto proyecto;
    private UnidadInmobiliaria unidad;
    private Cliente cliente;
    private AsesorInmobiliario asesor;
    private String copropietarios;

    private Adicional[] adicionales;
    private int numAdicionales;
    private PaquetePromocional paquete;

    private double precioTotalVenta;
    private double cuotaInicial;
    private double montoPagado;
    private String estadoVenta;
    private String historialEstados;

    private CuotaPago[] cronograma;
    private int numCuotas;
    private Comprobante[] comprobantes;
    private int numComprobantes;
    private String observacionesPostventa;

    public Venta(Proyecto proyecto, UnidadInmobiliaria unidad, Cliente cliente, AsesorInmobiliario asesor,
                 String copropietarios, double cuotaInicial, int numCuotas, PaquetePromocional paquete) {
        this.numeroContrato = "CTR-" + (++contadorContrato);
        this.proyecto = proyecto;
        this.unidad = unidad;
        this.cliente = cliente;
        this.asesor = asesor;
        this.copropietarios = copropietarios;
        this.cuotaInicial = cuotaInicial;
        this.numCuotas = numCuotas;
        this.paquete = paquete;
        this.adicionales = new Adicional[10];
        this.numAdicionales = 0;
        this.comprobantes = new Comprobante[40];
        this.numComprobantes = 0;
        this.observacionesPostventa = "";
        this.estadoVenta = "Separada";
        this.historialEstados = "Separada (Válido 15 días)";
        this.unidad.setEstado("Separada");
    }

    public void agregarAdicional(Adicional a) {
        if (numAdicionales < adicionales.length) {
            adicionales[numAdicionales++] = a;
        }
    }

    public void calcularTotalesYCronograma() {
        double precioUnidad = unidad.calcularPrecioFinal();
        double descuento = cliente.calcularDescuentoOBono(precioUnidad);
        double totalExtras = (paquete != null) ? paquete.getPrecioPromocionalCerrado() : 0.0;
        for (int i = 0; i < numAdicionales; i++) {
            totalExtras += adicionales[i].getPrecio();
        }
        this.precioTotalVenta = (precioUnidad - descuento) + totalExtras;

        double saldoFinanciar = precioTotalVenta - cuotaInicial;
        if (!cliente.getModalidad().equals("Contado")) {
            saldoFinanciar = saldoFinanciar * 0.30;
        }
        double valorCuota = saldoFinanciar / numCuotas;
        this.cronograma = new CuotaPago[numCuotas];
        for (int i = 0; i < numCuotas; i++) {
            cronograma[i] = new CuotaPago(i + 1, valorCuota);
        }
    }

    public Comprobante registrarPago(double monto, String tipoComp, String ruc, String razon, String concepto) {
        if (estadoVenta.equals("Entregada") || estadoVenta.equals("Desistida")) return null;
        this.montoPagado += monto;
        Comprobante c = new Comprobante(tipoComp, ruc, razon, concepto, monto);
        comprobantes[numComprobantes++] = c;
        return c;
    }

    public void firmarContrato(String tipoComp, String ruc, String razon) {
        if (estadoVenta.equals("Separada")) {
            registrarPago(cuotaInicial, tipoComp, ruc, razon, "Pago Cuota Inicial - " + numeroContrato);
            this.estadoVenta = "Contrato Firmado";
            this.unidad.setEstado("Vendida");
            this.historialEstados += " -> Contrato Firmado";
        }
    }

    public void desistirVenta() {
        if (!estadoVenta.equals("Entregada") && !estadoVenta.equals("Desistida")) {
            this.estadoVenta = "Desistida";
            this.unidad.setEstado("Disponible");
            this.historialEstados += " -> Desistida (Plazo 15d vencido)";
        }
    }

    public void evaluarMorosidad() {
        int vencidas = 0;
        for (int i = 0; i < numCuotas; i++) {
            if (cronograma[i].isVencida()) vencidas++;
        }
        if (vencidas >= 3 && !estadoVenta.equals("Entregada")) {
            this.estadoVenta = "En Morosidad";
            this.historialEstados += " -> En Morosidad";
        }
    }

    public boolean entregarUnidad() {
        TorreObra torre = proyecto.getTorreObra(unidad.getTorre());
        if (torre != null && torre.calcularAvancePonderado() >= 100.0 && getSaldoPendiente() <= 0.01) {
            this.estadoVenta = "Entregada";
            this.unidad.setEstado("Entregada");
            this.historialEstados += " -> Entregada";
            return true;
        }
        return false;
    }

    public double getSaldoPendiente() { return Math.max(0.0, precioTotalVenta - montoPagado); }
    public String getNumeroContrato() { return numeroContrato; }
    public Proyecto getProyecto() { return proyecto; }
    public UnidadInmobiliaria getUnidad() { return unidad; }
    public Cliente getCliente() { return cliente; }
    public AsesorInmobiliario getAsesor() { return asesor; }
    public double getPrecioTotalVenta() { return precioTotalVenta; }
    public double getCuotaInicial() { return cuotaInicial; }
    public double getMontoPagado() { return montoPagado; }
    public String getEstadoVenta() { return estadoVenta; }
    public CuotaPago[] getCronograma() { return cronograma; }
    public int getNumCuotas() { return numCuotas; }
    public String getObservacionesPostventa() { return observacionesPostventa; }
    public void setObservacionesPostventa(String obs) { this.observacionesPostventa = obs; }
}
