package com.labpresta.vista;

import com.labpresta.logica.PrestamoService;
import com.labpresta.modelo.Prestamo;
import com.labpresta.persistencia.PrestamoDAO;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

public class FrmPrestamosVencidos extends JFrame {

    private JTextField txtFechaReferencia;
    private JButton btnConsultar;
    private JLabel lblMensajeEstado;
    private JTable tablaVencidos;
    private DefaultTableModel modeloTabla;

    private final PrestamoService prestamoService;
    private final PrestamoDAO prestamoDAO;

    public FrmPrestamosVencidos() {
        this.prestamoService = new PrestamoService();
        this.prestamoDAO = new PrestamoDAO();

        setTitle("LabPresta - Préstamos Vencidos");
        setSize(780, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        inicializarComponentes();
        cargarPrestamosVencidos();
    }

    private void inicializarComponentes() {
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(5, 10, 0, 10));

        panelSuperior.add(new JLabel("Fecha de consulta (AAAA-MM-DD):"));
        txtFechaReferencia = new JTextField(LocalDate.now().toString(), 10);
        panelSuperior.add(txtFechaReferencia);

        btnConsultar = new JButton("Actualizar / Consultar");
        btnConsultar.addActionListener(e -> cargarPrestamosVencidos());
        panelSuperior.add(btnConsultar);

        lblMensajeEstado = new JLabel(" ");
        lblMensajeEstado.setFont(new Font("Arial", Font.BOLD, 13));
        panelSuperior.add(lblMensajeEstado);

        add(panelSuperior, BorderLayout.NORTH);

        String[] columnas = {"ID", "Equipo", "Usuario", "Teléfono", "Fecha Límite", "Días de Atraso"};
        modeloTabla = new DefaultTableModel(columnas, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaVencidos = new JTable(modeloTabla);
        JScrollPane scrollPane = new JScrollPane(tablaVencidos);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        add(scrollPane, BorderLayout.CENTER);
    }

    public void cargarPrestamosVencidos() {
        LocalDate fechaHoy;
        try {
            fechaHoy = LocalDate.parse(txtFechaReferencia.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Formato de fecha inválido. Use AAAA-MM-DD.", "Validación", JOptionPane.WARNING_MESSAGE);
            return;
        }

        modeloTabla.setRowCount(0);
        List<Prestamo> activos = prestamoDAO.listarActivosConDetalle();
        List<Prestamo> vencidos = prestamoService.obtenerPrestamosVencidos(activos, fechaHoy);

        if (vencidos.isEmpty()) {
            lblMensajeEstado.setForeground(new Color(0, 128, 0));
            lblMensajeEstado.setText("No hay préstamos vencidos");
        } else {
            lblMensajeEstado.setForeground(Color.RED);
            lblMensajeEstado.setText("Préstamos vencidos encontrados: " + vencidos.size());

            for (Prestamo p : vencidos) {
                String equipo = (p.getNombreEquipo() != null) ? p.getNombreEquipo() : p.getCodigoEquipo();
                String usuario = (p.getNombreUsuario() != null) ? p.getNombreUsuario() : p.getCedulaUsuario();
                String telefono = (p.getTelefonoUsuario() != null && !p.getTelefonoUsuario().isBlank())
                        ? p.getTelefonoUsuario() : "Sin registrar";

                modeloTabla.addRow(new Object[]{
                    p.getId(),
                    equipo,
                    usuario,
                    telefono,
                    p.getFechaLimite(),
                    p.getDiasAtraso() + " días"
                });
            }
        }
    }
}