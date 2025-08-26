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

public class MainMenu extends JFrame {
    public MainMenu() {
        super("Trabajos GUI - ULP");
        JPanel content = new JPanel(new GridBagLayout());
        content.setBorder(BorderFactory.createEmptyBorder(16,16,16,16));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8,8,8,8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel titulo = new JLabel("Selecciona un ejercicio para ejecutar:");
        titulo.setFont(titulo.getFont().deriveFont(Font.BOLD, 16f));

        JButton btnEj1 = new JButton("Ejercicio 1 - Login");
        JButton btnEj2 = new JButton("Ejercicio 2 - Convertidor °C → °F");

        gbc.gridx=0; gbc.gridy=0; content.add(titulo, gbc);
        gbc.gridx=0; gbc.gridy=1; content.add(btnEj1, gbc);
        gbc.gridx=0; gbc.gridy=2; content.add(btnEj2, gbc);

        btnEj1.addActionListener(e -> SwingUtilities.invokeLater(() -> new FormularioLogeo().setVisible(true)));
        btnEj2.addActionListener(e -> SwingUtilities.invokeLater(() -> new ConvertidorTiempo().setVisible(true)));

        setContentPane(content);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setResizable(false);
        setLocationRelativeTo(null); 
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}
