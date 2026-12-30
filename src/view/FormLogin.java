/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;
import dao.AuthDAO;
import java.awt.GridLayout;
import java.sql.SQLException;
import java.util.Arrays;
import javax.swing.*;
import model.UserSession;
/**
 *
 * @author Vaulthen
 */
public class FormLogin extends JFrame {
    private final JTextField txtUsername = new JTextField(15);
    private final JPasswordField txtPassword = new JPasswordField(15);
    private final JButton btnLogin = new JButton("Login");

    public FormLogin() {
        super("Login - Inventaris Lab SI");
        JPanel p = new JPanel(new GridLayout(3, 2, 8, 8));
        p.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        p.add(new JLabel("Username"));
        p.add(txtUsername);
        p.add(new JLabel("Password"));
        p.add(txtPassword);
        p.add(new JLabel());
        p.add(btnLogin);
        add(p);

        btnLogin.addActionListener(e -> prosesLogin());
        getRootPane().setDefaultButton(btnLogin);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void prosesLogin() {
        String username = txtUsername.getText().trim();
        char[] pass = txtPassword.getPassword();
        if (username.isEmpty() || pass.length == 0) {
            JOptionPane.showMessageDialog(this, "Username dan password wajib diisi.");
            return;
        }
        try {
            if (new AuthDAO().login(username, new String(pass))) {
                JOptionPane.showMessageDialog(this,
                        "Selamat datang, " + UserSession.getAktif().getNama());
            } else {
                JOptionPane.showMessageDialog(this, "Username atau password salah.");
                txtPassword.setText("");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal akses database: " + ex.getMessage());
        } finally {
            Arrays.fill(pass, '\0');
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FormLogin().setVisible(true));
    }
}
