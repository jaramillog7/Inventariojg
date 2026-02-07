package vista;

import conexion.ConexionBD;
import javax.swing.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Login extends JFrame {

    private JTextField txtUsuario;
    private JPasswordField txtClave;
    private JButton btnLogin;

    public Login() {
        setTitle("Login - Control de Inventario");
        setSize(400, 300);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(null);

        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(50, 70, 100, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(150, 70, 180, 25);
        add(txtUsuario);

        JLabel lblClave = new JLabel("Contraseña:");
        lblClave.setBounds(50, 110, 100, 25);
        add(lblClave);

        txtClave = new JPasswordField();
        txtClave.setBounds(150, 110, 180, 25);
        add(txtClave);

        btnLogin = new JButton("Iniciar");
        btnLogin.setBounds(150, 160, 100, 30);
        add(btnLogin);

        btnLogin.addActionListener(e -> login());
    }

    private void login() {
        String usuario = txtUsuario.getText();
        String clave = String.valueOf(txtClave.getPassword());

        if (usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete todos los campos");
            return;
        }

        try {
            Connection con = ConexionBD.getConnection();
            String sql = "SELECT * FROM usuarios WHERE nombre=? AND contraseña=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, usuario);
            ps.setString(2, clave);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                JOptionPane.showMessageDialog(this, "Bienvenido " + usuario);
                // Aquí luego abrimos el menú principal
                this.dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
