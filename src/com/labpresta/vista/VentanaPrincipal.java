package com.labpresta.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {

    private JButton btnGestionEquipos;
    private JButton btnGestionUsuarios;
    private JButton btnGestionPrestamos;
    private JButton btnPrestamosVencidos;

    public VentanaPrincipal() {
        setTitle("LabPresta - Menú Principal");
        setSize(420, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel lblTitulo = new JLabel("Sistema de Préstamos - LabPresta", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 16));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));
        add(lblTitulo, BorderLayout.NORTH);

        JPanel pnlBotones = new JPanel(new GridLayout(4, 1, 15, 15));
        pnlBotones.setBorder(BorderFactory.createEmptyBorder(15, 50, 30, 50));

        btnGestionEquipos = new JButton("Gestión de Equipos");
        btnGestionEquipos.setFont(new Font("Arial", Font.PLAIN, 14));

        btnGestionUsuarios = new JButton("Gestión de Usuarios");
        btnGestionUsuarios.setFont(new Font("Arial", Font.PLAIN, 14));

        btnGestionPrestamos = new JButton("Gestión de Préstamos y Devoluciones");
        btnGestionPrestamos.setFont(new Font("Arial", Font.PLAIN, 14));

        btnPrestamosVencidos = new JButton("Préstamos Vencidos");
        btnPrestamosVencidos.setFont(new Font("Arial", Font.PLAIN, 14));

        pnlBotones.add(btnGestionEquipos);
        pnlBotones.add(btnGestionUsuarios);
        pnlBotones.add(btnGestionPrestamos);
        pnlBotones.add(btnPrestamosVencidos);
        add(pnlBotones, BorderLayout.CENTER);
    }

    public JButton getBtnGestionEquipos() {
        return btnGestionEquipos;
    }

    public JButton getBtnGestionUsuarios() {
        return btnGestionUsuarios;
    }

    public JButton getBtnGestionPrestamos() {
        return btnGestionPrestamos;
    }

    public JButton getBtnPrestamosVencidos() {
        return btnPrestamosVencidos;
    }
}
