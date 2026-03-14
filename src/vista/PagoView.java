package vista;

import controlador.PagoController;
import modelo.Pago;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class PagoView extends JFrame {

    private PagoController controller;

    // Componentes de la interfaz
    private JTextField txtMetodo;
    private JTextField txtMonto;
    private JTextField txtFecha;
    private JTable tablaPagos;
    private DefaultTableModel modeloTabla;
    private int idSeleccionado = -1;

    public PagoView() {
        controller = new PagoController();
        setTitle("Administración de Pagos - Practica II");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        JPanel panelFormulario = new JPanel(new GridLayout(4, 2, 10, 10));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        panelFormulario.add(new JLabel("Método de Pago (ej. Tarjeta, Efectivo):"));
        txtMetodo = new JTextField();
        panelFormulario.add(txtMetodo);
        panelFormulario.add(new JLabel("Monto:"));
        txtMonto = new JTextField();
        panelFormulario.add(txtMonto);
        panelFormulario.add(new JLabel("Fecha (YYYY-MM-DD):"));
        txtFecha = new JTextField();
        panelFormulario.add(txtFecha);
        add(panelFormulario, BorderLayout.NORTH);
        String[] columnas = {"ID", "Método", "Monto", "Fecha"};
        modeloTabla = new DefaultTableModel(columnas, 0);
        tablaPagos = new JTable(modeloTabla);
        add(new JScrollPane(tablaPagos), BorderLayout.CENTER);
        tablaPagos.getSelectionModel().addListSelectionListener(e -> {
            if (tablaPagos.getSelectedRow() != -1) {
                int fila = tablaPagos.getSelectedRow();
                idSeleccionado = (int) tablaPagos.getValueAt(fila, 0);
                txtMetodo.setText(tablaPagos.getValueAt(fila, 1).toString());
                txtMonto.setText(tablaPagos.getValueAt(fila, 2).toString());
                txtFecha.setText(tablaPagos.getValueAt(fila, 3).toString());
            }
        });
        JPanel panelBotones = new JPanel();
        JButton btnMostrar = new JButton("Cargar Datos");
        JButton btnGuardar = new JButton("Guardar");
        JButton btnActualizar = new JButton("Actualizar");
        JButton btnEliminar = new JButton("Eliminar");
        panelBotones.add(btnMostrar);
        panelBotones.add(btnGuardar);
        panelBotones.add(btnActualizar);
        panelBotones.add(btnEliminar);
        add(panelBotones, BorderLayout.SOUTH);


        btnMostrar.addActionListener(e -> cargarDatosEnTabla());
        btnGuardar.addActionListener(e -> {
            try {
                Pago nuevoPago = new Pago(
                        txtMetodo.getText(),
                        Double.parseDouble(txtMonto.getText()),
                        txtFecha.getText()
                );
                if (controller.crearPago(nuevoPago)) {
                    JOptionPane.showMessageDialog(this, "Pago guardado con éxito.");
                    limpiarFormulario();
                    cargarDatosEnTabla();
                } else {
                    JOptionPane.showMessageDialog(this, "Error al guardar el pago.", "Error", JOptionPane.ERROR_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El monto debe ser un número válido.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnActualizar.addActionListener(e -> {
            if (idSeleccionado == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un pago de la tabla para actualizar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            try {
                Pago pagoActualizado = new Pago(
                        txtMetodo.getText(),
                        Double.parseDouble(txtMonto.getText()),
                        txtFecha.getText()
                );
                if (controller.actualizarPago(idSeleccionado, pagoActualizado)) {
                    JOptionPane.showMessageDialog(this, "Pago actualizado con éxito.");
                    limpiarFormulario();
                    cargarDatosEnTabla();
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "El monto debe ser un número válido.", "Error", JOptionPane.WARNING_MESSAGE);
            }
        });
        btnEliminar.addActionListener(e -> {
            if (idSeleccionado == -1) {
                JOptionPane.showMessageDialog(this, "Seleccione un pago de la tabla para eliminar.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int confirmacion = JOptionPane.showConfirmDialog(this, "¿Está seguro de eliminar este pago?", "Confirmar", JOptionPane.YES_NO_OPTION);
            if (confirmacion == JOptionPane.YES_OPTION) {
                if (controller.eliminarPago(idSeleccionado)) {
                    JOptionPane.showMessageDialog(this, "Pago eliminado.");
                    limpiarFormulario();
                    cargarDatosEnTabla();
                }
            }
        });
    }
    private void cargarDatosEnTabla() {
        modeloTabla.setRowCount(0);
        List<Pago> lista = controller.listarPagos();
        for (Pago p : lista) {
            modeloTabla.addRow(new Object[]{p.getId(), p.getMetodo(), p.getMonto(), p.getFecha()});
        }
    }

    private void limpiarFormulario() {
        txtMetodo.setText("");
        txtMonto.setText("");
        txtFecha.setText("");
        idSeleccionado = -1;
        tablaPagos.clearSelection();
    }
}