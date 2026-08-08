
package ventas.vista;

import ventas.dao.ClienteDAO;
import ventas.modelo.Cliente;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Optional;

public class VentanaActualizarCliente extends JDialog {

    private final ClienteDAO dao;
    private final VentanaPrincipal principal;

    private final JTextField campoCodigo = new JTextField(15);
    private final JTextField campoNombre = new JTextField(15);
    private final JTextField campoApellido = new JTextField(15);
    private final JTextField campoEmail = new JTextField(15);
    private final JTextField campoTelefono = new JTextField(15);
    private final JButton botonGuardar = new JButton("Guardar");

    private Cliente clienteEncontrado;

    public VentanaActualizarCliente(VentanaPrincipal principal, ClienteDAO dao){
        super(principal, "Actualizar cliente", true);
        this.principal = principal;
        this.dao = dao;

        JButton botonBuscar = new JButton("Buscar");
        botonBuscar.addActionListener(e -> buscar());
        botonGuardar.addActionListener(e -> guardar());
        botonGuardar.setEnabled(false);
        habilitarCampos(false);

        JPanel panelBusqueda = new JPanel(new FlowLayout());
        panelBusqueda.add(new JLabel("Código a buscar:"));
        panelBusqueda.add(campoCodigo);
        panelBusqueda.add(botonBuscar);

        JPanel panelDatos = new JPanel(new GridLayout(0, 2, 8, 8));
        panelDatos.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panelDatos.add(new JLabel("Nombre:"));
        panelDatos.add(campoNombre);
        panelDatos.add(new JLabel("Apellido:"));
        panelDatos.add(campoApellido);
        panelDatos.add(new JLabel("Email:"));
        panelDatos.add(campoEmail);
        panelDatos.add(new JLabel("Teléfono:"));
        panelDatos.add(campoTelefono);

        setLayout(new BorderLayout());
        add(panelBusqueda, BorderLayout.NORTH);
        add(panelDatos, BorderLayout.CENTER);
        add(botonGuardar, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(principal);
    }

    private void habilitarCampos(boolean habilitado){
        campoNombre.setEnabled(habilitado);
        campoApellido.setEnabled(habilitado);
        campoEmail.setEnabled(habilitado);
        campoTelefono.setEnabled(habilitado);
    }

    private void buscar(){
        String codigo = campoCodigo.getText().trim();
        if (codigo.isEmpty()) return;

        try {
            Optional<Cliente> encontrado = dao.buscarPorCodigo(codigo);
            if (encontrado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No existe un cliente con código " + codigo,
                        "No encontrado", JOptionPane.WARNING_MESSAGE);
                botonGuardar.setEnabled(false);
                habilitarCampos(false);
                return;
            }
            clienteEncontrado = encontrado.get();
            campoNombre.setText(clienteEncontrado.getNombre());
            campoApellido.setText(clienteEncontrado.getApellido());
            campoEmail.setText(clienteEncontrado.getEmail());
            campoTelefono.setText(clienteEncontrado.getTelefono());
            habilitarCampos(true);
            botonGuardar.setEnabled(true);
        } catch (SQLException ex) {
            principal.mostrarError(ex);
        }
    }

    private void guardar(){
        if (clienteEncontrado == null) return;

        Cliente actualizado = new Cliente(clienteEncontrado.getCodigo(),
                campoNombre.getText().trim(), campoApellido.getText().trim(),
                campoEmail.getText().trim(), campoTelefono.getText().trim(),
                clienteEncontrado.getFechaRegistro());
        try {
            dao.actualizar(actualizado);
            JOptionPane.showMessageDialog(this, "Cliente actualizado correctamente.");
            principal.refrescarTabla();
            dispose();
        } catch (SQLException ex) {
            principal.mostrarError(ex);
        }
    }
}
