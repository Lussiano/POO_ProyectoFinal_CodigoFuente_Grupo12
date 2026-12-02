package modelo;

public class Comprobante implements ComprobanteEmitible {
    private static int correlativo = 1;
    private String numeroComprobante;
    private String tipoComprobante;
    private String ruc;
    private String razonSocial;
    private String concepto;
    private double montoTotal;
    private double igvGravado;

    public Comprobante(String tipoComprobante, String ruc, String razonSocial, String concepto, double montoTotal) {
        this.tipoComprobante = tipoComprobante;
        this.numeroComprobante = (tipoComprobante.equals("FACTURA") ? "F001-" : "B001-") + String.format("%06d", correlativo++);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.concepto = concepto;
        this.montoTotal = montoTotal;
        double valorConstruccionConIgv = montoTotal * 0.50;
        double baseConstruccion = valorConstruccionConIgv / 1.18;
        this.igvGravado = valorConstruccionConIgv - baseConstruccion;
    }

    @Override
    public String generarDetalleComprobante() {
        StringBuilder sb = new StringBuilder();
        sb.append("=== ").append(tipoComprobante).append(" DE VENTA ELECTRÓNICA ===\n");
        sb.append("Nro: ").append(numeroComprobante).append("\n");
        if (tipoComprobante.equals("FACTURA")) {
            sb.append("RUC: ").append(ruc).append(" | Razón Social: ").append(razonSocial).append("\n");
        }
        sb.append("Concepto: ").append(concepto).append("\n");
        sb.append(String.format("Terreno (50%% Inafecto): S/ %.2f\n", montoTotal * 0.50));
        sb.append(String.format("IGV Construcción (18%%): S/ %.2f\n", igvGravado));
        sb.append(String.format("TOTAL PAGADO: S/ %.2f\n", montoTotal));
        return sb.toString();
    }

    public double getMontoTotal() { return montoTotal; }
}
