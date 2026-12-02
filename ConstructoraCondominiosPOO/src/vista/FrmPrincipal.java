package vista;

import gestion.SistemaConstructora;
import modelo.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FrmPrincipal extends JFrame {
    private SistemaConstructora sistema;
    private JTabbedPane tabs;

    public FrmPrincipal(SistemaConstructora sistema) {
        this.sistema = sistema;
        Empleado emp = sistema.getUsuarioLogueado();
        setTitle("Sistema Constructora | Usuario: " + emp.getNombreCompleto() + " [" + emp.getRol() + "]");
        setSize(980, 620);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        tabs = new JTabbedPane();
        String rol = emp.getRol();

        if (rol.equals("Administrador")) {
            tabs.addTab("1. Gestión de Personal (RF01)", crearPanelPersonal());
            tabs.addTab("2. Proyectos y Unidades (RF02)", crearPanelMapaTorre());
            tabs.addTab("3. Reportes Gerenciales (RF08)", crearPanelReportes());
        } else if (rol.equals("Asesor Inmobiliario")) {
            tabs.addTab("1. Disponibilidad por Torre/Piso (RF10)", crearPanelMapaTorre());
            tabs.addTab("2. Separación y Ventas (RF05/RF07)", crearPanelVentas());
            tabs.addTab("3. Reportes Comerciales (RF08)", crearPanelReportes());
        } else if (rol.equals("Ingeniero Residente")) {
            tabs.addTab("1. Avance de Obra y Entrega (RF06)", crearPanelIngenieria());
            tabs.addTab("2. Estado de Unidades (RF10)", crearPanelMapaTorre());
        }

        JButton btnCerrarSesion = new JButton("Cerrar Sesión");
        btnCerrarSesion.addActionListener(e -> {
            new FrmLogin(sistema).setVisible(true);
            this.dispose();
        });

        JPanel topBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        topBar.add(new JLabel("Rol Activo: " + rol + "   "));
        topBar.add(btnCerrarSesion);

        add(topBar, BorderLayout.NORTH);
        add(tabs, BorderLayout.CENTER);
    }

    private JPanel crearPanelPersonal() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        DefaultTableModel modeloTabla = new DefaultTableModel(new String[]{"DNI", "Nombres", "Apellidos", "Usuario", "Rol"}, 0);
        JTable tabla = new JTable(modeloTabla);

        Runnable refrescar = () -> {
            modeloTabla.setRowCount(0);
            for (int i = 0; i < sistema.getNumEmpleados(); i++) {
                Empleado e = sistema.getEmpleados()[i];
                modeloTabla.addRow(new Object[]{e.getDni(), e.getNombres(), e.getApellidos(), e.getUsuario(), e.getRol()});
            }
        };
        refrescar.run();

        JPanel form = new JPanel(new GridLayout(2, 6, 5, 5));
        JTextField txtDni = new JTextField();
        JTextField txtNom = new JTextField();
        JTextField txtApe = new JTextField();
        JTextField txtUsu = new JTextField();
        JTextField txtPas = new JTextField();
        JComboBox<String> cboRol = new JComboBox<>(new String[]{"Administrador", "Asesor Inmobiliario", "Ingeniero Residente"});

        form.add(new JLabel("DNI:")); form.add(new JLabel("Nombres:")); form.add(new JLabel("Apellidos:"));
        form.add(new JLabel("Usuario:")); form.add(new JLabel("Contraseña:")); form.add(new JLabel("Rol:"));
        form.add(txtDni); form.add(txtNom); form.add(txtApe); form.add(txtUsu); form.add(txtPas); form.add(cboRol);

        JButton btnGuardar = new JButton("Registrar Empleado");
        btnGuardar.addActionListener(e -> {
            String rolSel = (String) cboRol.getSelectedItem();
            Empleado nuevo;
            if (rolSel.equals("Administrador")) {
                nuevo = new Administrador(txtDni.getText(), txtNom.getText(), txtApe.getText(), txtUsu.getText(), txtPas.getText());
            } else if (rolSel.equals("Asesor Inmobiliario")) {
                nuevo = new AsesorInmobiliario(txtDni.getText(), txtNom.getText(), txtApe.getText(), txtUsu.getText(), txtPas.getText());
            } else {
                String cip = JOptionPane.showInputDialog(this, "Ingrese Nro. CIP del Ingeniero:");
                nuevo = new IngenieroResidente(txtDni.getText(), txtNom.getText(), txtApe.getText(), txtUsu.getText(), txtPas.getText(), cip, "PRJ-01");
            }
            String res = sistema.registrarEmpleado(nuevo);
            if (res.equals("OK")) {
                refrescar.run();
                JOptionPane.showMessageDialog(this, "Empleado registrado.");
            } else {
                JOptionPane.showMessageDialog(this, res, "Error de Validación", JOptionPane.ERROR_MESSAGE);
            }
        });

        JPanel norte = new JPanel(new BorderLayout());
        norte.add(form, BorderLayout.CENTER);
        norte.add(btnGuardar, BorderLayout.EAST);

        panel.add(norte, BorderLayout.NORTH);
        panel.add(new JScrollPane(tabla), BorderLayout.CENTER);
        return panel;
    }

    private JPanel crearPanelMapaTorre() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        Proyecto p = sistema.getProyectos()[0];

        JLabel lblHeader = new JLabel("Proyecto: " + p.getNombre() + " (" + p.getDistrito() + ") | Verde=Disponible, Amarillo=Separada, Rojo=Vendida, Azul=Entregada", SwingConstants.CENTER);
        lblHeader.setFont(new Font("Segoe UI", Font.BOLD, 12));
        panel.add(lblHeader, BorderLayout.NORTH);

        JPanel gridUnidades = new JPanel(new GridLayout(0, 4, 10, 10));
        gridUnidades.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        Runnable dibujarUnidades = () -> {
            gridUnidades.removeAll();
            for (int i = 0; i < p.getNumUnidades(); i++) {
                UnidadInmobiliaria u = p.getUnidades()[i];
                JButton btnDpto = new JButton("<html><center><b>" + u.getCodigo() + " (" + u.getTipo() + ")</b><br>" +
                        "Torre " + u.getTorre() + " - Piso " + u.getPiso() + "<br>" +
                        String.format("S/ %,.2f", u.calcularPrecioFinal()) + "<br>[" + u.getEstado() + "]</center></html>");

                switch (u.getEstado()) {
                    case "Disponible": btnDpto.setBackground(new Color(144, 238, 144)); break;
                    case "Separada":   btnDpto.setBackground(new Color(255, 245, 157)); break;
                    case "Vendida":    btnDpto.setBackground(new Color(255, 138, 128)); break;
                    case "Entregada":  btnDpto.setBackground(new Color(130, 177, 255)); break;
                }
                gridUnidades.add(btnDpto);
            }
            gridUnidades.revalidate();
            gridUnidades.repaint();
        };
        dibujarUnidades.run();

        JButton btnRefrescar = new JButton("Actualizar Mapa de Unidades");
        btnRefrescar.addActionListener(e -> dibujarUnidades.run());

        panel.add(new JScrollPane(gridUnidades), BorderLayout.CENTER);
        panel.add(btnRefrescar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelVentas() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        Proyecto p = sistema.getProyectos()[0];

        JPanel form = new JPanel(new GridLayout(3, 4, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Nueva Separación de Unidad (RF05)"));

        JComboBox<String> cboUnidad = new JComboBox<>();
        for (int i = 0; i < p.getNumUnidades(); i++) cboUnidad.addItem(p.getUnidades()[i].getCodigo());

        JComboBox<String> cboCliente = new JComboBox<>();
        for (int i = 0; i < sistema.getNumClientes(); i++) {
            Cliente c = sistema.getClientes()[i];
            cboCliente.addItem(c.getDni() + " - " + c.getNombreCompleto() + " (" + c.getModalidad() + ")");
        }

        JTextField txtInicial = new JTextField("65000");
        JTextField txtCuotas = new JTextField("12");
        JCheckBox chkPaquete = new JCheckBox("Incluir Pack Full Equipado (S/ 68,000)");
        JButton btnSeparar = new JButton("Registrar Separación");

        form.add(new JLabel("Unidad:")); form.add(cboUnidad);
        form.add(new JLabel("Cliente:")); form.add(cboCliente);
        form.add(new JLabel("Cuota Inicial (S/):")); form.add(txtInicial);
        form.add(new JLabel("Cuotas Directas (1-24):")); form.add(txtCuotas);
        form.add(chkPaquete); form.add(new JLabel("")); form.add(new JLabel("")); form.add(btnSeparar);

        DefaultTableModel modVentas = new DefaultTableModel(new String[]{"Contrato", "Unidad", "Cliente", "Total Venta", "Pagado", "Saldo", "Estado"}, 0);
        JTable tblVentas = new JTable(modVentas);

        Runnable refrescarVentas = () -> {
            modVentas.setRowCount(0);
            for (int i = 0; i < sistema.getNumVentas(); i++) {
                Venta v = sistema.getVentas()[i];
                modVentas.addRow(new Object[]{
                        v.getNumeroContrato(), v.getUnidad().getCodigo(), v.getCliente().getNombreCompleto(),
                        String.format("%.2f", v.getPrecioTotalVenta()), String.format("%.2f", v.getMontoPagado()),
                        String.format("%.2f", v.getSaldoPendiente()), v.getEstadoVenta()
                });
            }
        };

        btnSeparar.addActionListener(e -> {
            UnidadInmobiliaria u = p.buscarUnidad((String) cboUnidad.getSelectedItem());
            Cliente c = sistema.getClientes()[cboCliente.getSelectedIndex()];
            double ini = Double.parseDouble(txtInicial.getText());
            int cuotas = Integer.parseInt(txtCuotas.getText());
            PaquetePromocional pack = chkPaquete.isSelected() ? sistema.getPaquetes()[0] : null;

            String res = sistema.registrarVenta(p, u, c, "", ini, cuotas, new Adicional[0], 0, pack);
            if (res.startsWith("OK:")) {
                refrescarVentas.run();
                JOptionPane.showMessageDialog(this, "Separación exitosa. Contrato: " + res.substring(3));
            } else {
                JOptionPane.showMessageDialog(this, res, "Rechazo de Operación", JOptionPane.WARNING_MESSAGE);
            }
        });

        JButton btnFirmar = new JButton("Firmar Contrato y Emitir Comprobante (RF06/RF07)");
        btnFirmar.addActionListener(e -> {
            int row = tblVentas.getSelectedRow();
            if (row >= 0) {
                Venta v = sistema.getVentas()[row];
                String[] tipos = {"BOLETA", "FACTURA"};
                String tipo = (String) JOptionPane.showInputDialog(this, "Tipo Comprobante:", "Facturación", JOptionPane.QUESTION_MESSAGE, null, tipos, tipos[0]);
                String ruc = "", razon = "";
                if ("FACTURA".equals(tipo)) {
                    ruc = JOptionPane.showInputDialog(this, "Ingrese RUC:");
                    razon = JOptionPane.showInputDialog(this, "Ingrese Razón Social:");
                }
                v.firmarContrato(tipo, ruc, razon);
                refrescarVentas.run();
                JOptionPane.showMessageDialog(this, "Contrato firmado y cuota inicial facturada.");
            }
        });

        panel.add(form, BorderLayout.NORTH);
        panel.add(new JScrollPane(tblVentas), BorderLayout.CENTER);
        panel.add(btnFirmar, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel crearPanelIngenieria() {
        JPanel panel = new JPanel(new GridLayout(6, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(30, 150, 30, 150));
        Proyecto p = sistema.getProyectos()[0];

        JTextField txtEst = new JTextField("100");
        JTextField txtAlb = new JTextField("100");
        JTextField txtIns = new JTextField("100");
        JTextField txtAca = new JTextField("100");
        JLabel lblTotal = new JLabel("Avance Ponderado Torre 1: 0.0%");

        panel.add(new JLabel("% Estructuras (35%):")); panel.add(txtEst);
        panel.add(new JLabel("% Albañilería (25%):")); panel.add(txtAlb);
        panel.add(new JLabel("% Instalaciones (20%):")); panel.add(txtIns);
        panel.add(new JLabel("% Acabados (20%):")); panel.add(txtAca);

        JButton btnActualizar = new JButton("Guardar Avance Torre 1");
        btnActualizar.addActionListener(e -> {
            TorreObra t = p.getTorreObra(1);
            t.actualizarAvance(Double.parseDouble(txtEst.getText()), Double.parseDouble(txtAlb.getText()),
                    Double.parseDouble(txtIns.getText()), Double.parseDouble(txtAca.getText()));
            lblTotal.setText(String.format("Avance Ponderado Torre 1: %.2f%%", t.calcularAvancePonderado()));
        });

        panel.add(btnActualizar); panel.add(lblTotal);
        return panel;
    }

    private JPanel crearPanelReportes() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        JTextArea txtReporte = new JTextArea();
        txtReporte.setFont(new Font("Consolas", Font.PLAIN, 13));
        txtReporte.setEditable(false);

        JButton btnGenerar = new JButton("Generar Reporte de Inventario y Ventas");
        btnGenerar.addActionListener(e -> {
            Proyecto p = sistema.getProyectos()[0];
            int disp = 0, sep = 0, vend = 0, entr = 0;
            for (int i = 0; i < p.getNumUnidades(); i++) {
                switch (p.getUnidades()[i].getEstado()) {
                    case "Disponible": disp++; break;
                    case "Separada": sep++; break;
                    case "Vendida": vend++; break;
                    case "Entregada": entr++; break;
                }
            }
            double totalVendido = 0;
            for (int i = 0; i < sistema.getNumVentas(); i++) {
                if (!sistema.getVentas()[i].getEstadoVenta().equals("Desistida")) {
                    totalVendido += sistema.getVentas()[i].getPrecioTotalVenta();
                }
            }
            txtReporte.setText(
                "=== REPORTE GERENCIAL DE INVENTARIO Y VENTAS ===\n" +
                "Proyecto: " + p.getNombre() + " (" + p.getDistrito() + ")\n" +
                "-------------------------------------------------\n" +
                "Unidades Disponibles : " + disp + "\n" +
                "Unidades Separadas   : " + sep + "\n" +
                "Unidades Vendidas    : " + vend + "\n" +
                "Unidades Entregadas  : " + entr + "\n" +
                "-------------------------------------------------\n" +
                String.format("Monto Total Colocado : S/ %,.2f\n", totalVendido)
            );
        });

        panel.add(btnGenerar, BorderLayout.NORTH);
        panel.add(new JScrollPane(txtReporte), BorderLayout.CENTER);
        return panel;
    }
}
