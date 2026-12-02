package vista;

import gestion.SistemaConstructora;
import javax.swing.*;
import java.awt.*;

public class FrmLogin extends JFrame {
    private SistemaConstructora sistema;
    private JTextField txtUsuario;
    private JPasswordField txtPassword;

    public FrmLogin(SistemaConstructora sistema) {
        this.sistema = sistema;
        setTitle("Login - Constructora e Inmobiliaria Lima");
        setSize(380, 230);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("ACCESO AL SISTEMA INMOBILIARIO", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(15, 0, 5, 0));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlForm = new JPanel(new GridLayout(2, 2, 10, 10));
        pnlForm.setBorder(BorderFactory.createEmptyBorder(10, 25, 10, 25));
        pnlForm.add(new JLabel("Usuario:"));
        txtUsuario = new JTextField();
        pnlForm.add(txtUsuario);

        pnlForm.add(new JLabel("Contraseña:"));
        txtPassword = new JPasswordField();
        pnlForm.add(txtPassword);
        add(pnlForm, BorderLayout.CENTER);

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.addActionListener(e -> autenticar());
        JPanel pnlSur = new JPanel();
        pnlSur.add(btnIngresar);
        add(pnlSur, BorderLayout.SOUTH);
    }

    private void autenticar() {
        String u = txtUsuario.getText().trim();
        String p = new String(txtPassword.getPassword());
        if (sistema.login(u, p)) {
            new FrmPrincipal(sistema).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas.", "Acceso Denegado", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SistemaConstructora sis = new SistemaConstructora();
            new FrmLogin(sis).setVisible(true);
        });
    }
}
