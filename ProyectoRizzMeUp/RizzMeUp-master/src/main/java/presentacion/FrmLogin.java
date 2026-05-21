package presentacion;

import dto.UsuarioDTO;
import infraestructura.ActualizarPersonas;
import infraestructura.IActualizarPersonas;
import java.awt.Color;
import java.awt.Font;
import javax.swing.*;

public class FrmLogin extends JFrame {

    private JTextField txtCorreo;
    private JPasswordField txtContrasena;
    private JButton btnIniciarSesion;
    private JButton btnIrRegistro;

    public FrmLogin() {
        initComponents();
    }

    private void initComponents() {
        setTitle("RizzMeUp - Iniciar Sesion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 500);
        setLocationRelativeTo(null);
        setResizable(false);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 240, 245));

        JLabel lblTitulo = new JLabel("RizzMeUp");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 36));
        lblTitulo.setForeground(new Color(255, 105, 180));
        lblTitulo.setBounds(110, 50, 200, 50);
        add(lblTitulo);

        JLabel lblCorreo = new JLabel("Correo Electronico:");
        lblCorreo.setBounds(50, 150, 300, 25);
        add(lblCorreo);

        txtCorreo = new JTextField();
        txtCorreo.setBounds(50, 180, 300, 35);
        add(txtCorreo);

        JLabel lblContra = new JLabel("Contrasena:");
        lblContra.setBounds(50, 230, 300, 25);
        add(lblContra);

        txtContrasena = new JPasswordField();
        txtContrasena.setBounds(50, 260, 300, 35);
        add(txtContrasena);

        btnIniciarSesion = new JButton("Iniciar Sesion");
        btnIniciarSesion.setBounds(50, 330, 300, 45);
        btnIniciarSesion.setBackground(new Color(255, 105, 180));
        btnIniciarSesion.setForeground(Color.WHITE);
        btnIniciarSesion.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnIniciarSesion.setFocusPainted(false);
        add(btnIniciarSesion);

        btnIrRegistro = new JButton("Â¿No tienes cuenta? Registrate aqui");
        btnIrRegistro.setBounds(50, 390, 300, 30);
        btnIrRegistro.setContentAreaFilled(false);
        btnIrRegistro.setBorderPainted(false);
        btnIrRegistro.setForeground(new Color(100, 100, 255));
        add(btnIrRegistro);

        // Eventos
        btnIniciarSesion.addActionListener(e -> iniciarSesion());
        btnIrRegistro.addActionListener(e -> {
            new FrmRegistro().setVisible(true);
            dispose();
        });
    }

    private void iniciarSesion() {
        try {
            IActualizarPersonas infra = new ActualizarPersonas();

            String correoIngresado = txtCorreo.getText().trim().toLowerCase();
            System.out.println("[Login] Buscando usuario con correo: '" + correoIngresado + "'");

            UsuarioDTO perfil = infra.obtenerPerfilPorCorreo(correoIngresado);

            if (perfil == null) {
                System.out.println("[Login] No se encontro usuario con correo: '" + correoIngresado + "'");
                JOptionPane.showMessageDialog(
                        this,
                        "No se encontro un usuario con ese correo:\n" + correoIngresado,
                        "Error de Login",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            System.out.println("[Login] Usuario encontrado: " + perfil.getNombre() + " | Rol: " + perfil.getRol());

            if (!java.util.Objects.equals(
                    perfil.getContrasena(),
                    new String(txtContrasena.getPassword()))) {
                JOptionPane.showMessageDialog(
                        this,
                        "Contrasena incorrecta.",
                        "Error de Login",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            SesionUsuario.getInstancia().iniciarSesion(perfil);

            if ("ADMIN".equals(perfil.getRol())) {
                abrirPantallaAdmin();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Bienvenido, " + perfil.getNombre() + "!");
                // sin constructor con parametros, se usa el original
                FrmPrincipal frm = new FrmPrincipal(false);
                frm.setVisible(true);
                dispose();
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(
                    this,
                    "Error de conexion: " + ex.getMessage());
        }
    }

    private void abrirPantallaAdmin() {
        javax.swing.JFrame frameAdmin
                = new javax.swing.JFrame("Rizz Me Up - Administrador");

        frameAdmin.setDefaultCloseOperation(
                javax.swing.JFrame.EXIT_ON_CLOSE);
        frameAdmin.setSize(860, 770);
        frameAdmin.setLocationRelativeTo(null);
        frameAdmin.setResizable(false);

        presentacion.IContenedorPrincipal contenedor
                = new presentacion.IContenedorPrincipal() {
            @Override
            public void mostrarPanel(javax.swing.JPanel panel) {
                frameAdmin.getContentPane().removeAll();
                frameAdmin.getContentPane().add(panel);
                frameAdmin.revalidate();
                frameAdmin.repaint();
            }
        };

        presentacion.CoordinadorAplicacion
                .getInstancia()
                .setContenedorPrincipal(contenedor);

        // pasa el contenedor a la bandeja para que pueda navegar
        presentacion.FrmBandejaReportes bandeja
                = new presentacion.FrmBandejaReportes(contenedor);

        frameAdmin.getContentPane().add(bandeja);
        frameAdmin.setVisible(true);
        dispose();
    }
}
