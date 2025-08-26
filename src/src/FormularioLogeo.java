/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package src;
/**
 *
 * @author Manuel Zuniga
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class FormularioLogeo extends JFrame {
    private final JTextField txtMail;
    private final JPasswordField txtPass;

    public FormularioLogeo() {
        super("Formulario de Login - ULP");

        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 6, 6, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblMail = new JLabel("Mail institucional:");
        JLabel lblPass = new JLabel("Contraseña:");
        txtMail = new JTextField(22);
        txtPass = new JPasswordField(22);

        JButton btnRegistrar = new JButton("Registrar");
        JButton btnVer = new JButton("Ver");
        JButton btnOcultar = new JButton("Ocultar");

        gbc.gridx=0; gbc.gridy=0; content.add(lblMail, gbc);
        gbc.gridx=1; gbc.gridy=0; content.add(txtMail, gbc);
        gbc.gridx=0; gbc.gridy=1; content.add(lblPass, gbc);
        gbc.gridx=1; gbc.gridy=1; content.add(txtPass, gbc);

        JPanel panelVerOcultar = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        panelVerOcultar.add(btnVer);
        panelVerOcultar.add(btnOcultar);
        gbc.gridx=1; gbc.gridy=2; content.add(panelVerOcultar, gbc);

        gbc.gridx=0; gbc.gridy=3; gbc.gridwidth=2; content.add(btnRegistrar, gbc);

        btnRegistrar.addActionListener(e -> onRegistrar());
        btnVer.addActionListener(e -> txtPass.setEchoChar((char)0));
        btnOcultar.addActionListener(e -> txtPass.setEchoChar('*'));

        ActionListener enter = e -> onRegistrar();
        txtMail.addActionListener(enter);
        txtPass.addActionListener(enter);

        setContentPane(content);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        txtPass.setEchoChar('*');
    }

    private void onRegistrar() {
        String mailValido = "alumno@ulp.edu.ar";
        String passValida = "12345678";
        String mail = txtMail.getText().trim();
        String pass = new String(txtPass.getPassword());

        if (mail.equals(mailValido) && pass.equals(passValida)) {
            JOptionPane.showMessageDialog(this, "¡Bienvenido/a!", "Acceso concedido", JOptionPane.INFORMATION_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(this, "Usuario y/o contraseña incorrectos", "Error de autenticación", JOptionPane.ERROR_MESSAGE);
        }
    }
}
