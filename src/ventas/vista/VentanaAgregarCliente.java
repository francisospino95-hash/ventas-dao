
package ventas.vista;

import ventas.dao.ClienteDAO;
import ventas.modelo.Cliente;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

public class VentanaAgregarCliente extends JDialog {

    private final ClienteDAO dao;
    private final VentanaPrincipal principal;

    private final JTextField campoCodigo = new JTextField(15);
    private final JTextField campoNombre = new JTextField(15);
    private final JTextField campoApellido = new JTextField(15);
    private final JTextField campoEmail = new JTextField(15);
    private final JTextField campoTelefono = new JTextField(15);

    public VentanaAgregarCliente(VentanaPrincipal principal, ClienteDAO dao){
        super(principal, "Agregar cliente", true);
        this.principal = principal;
        this.dao = dao;

        JPanel panel = new JPanel(new GridLayout(0, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("Código:"));
        panel.add(campoCodigo);
        panel.add(new JLabel("Nombre:"));
        panel.add(campoNombre);
        panel.add(new JLabel("Apellido:"));
        panel.add(campoApellido);
        panel.add(new JLabel("Email:"));
        panel.add(campoEmail);
        panel.add(new JLabel("Teléfono:"));
        panel.add(campoTelefono);

        JButton botonGuardar = new JButton("Guardar");
        botonGuardar.addActionListener(e -> guardar());

        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(botonGuardar, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(principal);
    }

    private void guardar(){
        String codigo = campoCodigo.getText().trim();
        String nombre = campoNombre.getText().trim();
        String apellido = campoApellido.getText().trim();

        if (codigo.isEmpty() || nombre.isEmpty() || apellido.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Código, nombre y apellido son obligatorios.",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Cliente nuevo = Cliente.nuevo(codigo, nombre, apellido,
                campoEmail.getText().trim(), campoTelefono.getText().trim());
        try {
            dao.agregar(nuevo);
            JOptionPane.showMessageDialog(this, "Cliente agregado correctamente.");
            principal.refrescarTabla();
            dispose();
        } catch (SQLException ex) {
            principal.mostrarError(ex);
        }
    }
}
