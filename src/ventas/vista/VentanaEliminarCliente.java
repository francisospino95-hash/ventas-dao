
package ventas.vista;

import ventas.dao.ClienteDAO;
import ventas.modelo.Cliente;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.Optional;

public class VentanaEliminarCliente extends JDialog {

    private final ClienteDAO dao;
    private final VentanaPrincipal principal;
    private final JTextField campoCodigo = new JTextField(15);

    public VentanaEliminarCliente(VentanaPrincipal principal, ClienteDAO dao){
        super(principal, "Eliminar cliente", true);
        this.principal = principal;
        this.dao = dao;

        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("Código del cliente:"));
        panel.add(campoCodigo);

        JButton botonEliminar = new JButton("Eliminar");
        botonEliminar.addActionListener(e -> eliminar());

        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(botonEliminar, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(principal);
    }

    private void eliminar(){
        String codigo = campoCodigo.getText().trim();
        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingresa un código.", "Dato faltante", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            Optional<Cliente> encontrado = dao.buscarPorCodigo(codigo);
            if (encontrado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No existe un cliente con código " + codigo,
                        "No encontrado", JOptionPane.WARNING_MESSAGE);
                return;
            }

            Cliente cliente = encontrado.get();
            String mensaje = "¿Eliminar este cliente?\n\n" +
                    "Código: " + cliente.getCodigo() + "\n" +
                    "Nombre: " + cliente.getNombreCompleto() + "\n" +
                    "Email: " + cliente.getEmail() + "\n" +
                    "Teléfono: " + cliente.getTelefono();

            int confirmacion = JOptionPane.showConfirmDialog(this, mensaje,
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

            if (confirmacion == JOptionPane.YES_OPTION) {
                dao.eliminar(codigo);
                JOptionPane.showMessageDialog(this, "Cliente eliminado.");
                principal.refrescarTabla();
                dispose();
            }
        } catch (SQLException ex) {
            principal.mostrarError(ex);
        }
    }
}
