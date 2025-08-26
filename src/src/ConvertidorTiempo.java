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

public class ConvertidorTiempo extends JFrame {
    private final JTextField txtCelsius;

    public ConvertidorTiempo() {
        super("Convertidor de Temperatura - °C a °F");

        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6,6,6,6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblC = new JLabel("Temperatura en °C:");
        txtCelsius = new JTextField(12);
        JButton btnConvertir = new JButton("Convertir");

        gbc.gridx=0; gbc.gridy=0; content.add(lblC, gbc);
        gbc.gridx=1; gbc.gridy=0; content.add(txtCelsius, gbc);
        gbc.gridx=0; gbc.gridy=1; gbc.gridwidth=2; content.add(btnConvertir, gbc);

        btnConvertir.addActionListener(e -> convertir());

        setContentPane(content);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void convertir() {
        String cText = txtCelsius.getText().trim();
        if (cText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresá una temperatura en °C.", "Dato requerido", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            double c = Double.parseDouble(cText.replace(",", ".")); // admite coma
            double f = c * 9.0/5.0 + 32.0;
            JOptionPane.showMessageDialog(this,
                    String.format("%.2f °C = %.2f °F", c, f),
                    "Resultado",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Valor inválido. Usá números (ej: 36.6).", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}

