
package ventas.vista;

import ventas.dao.ClienteDAO;
import ventas.modelo.Cliente;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class VentanaBuscarCliente extends JDialog {

    private final ClienteDAO dao;
    private final VentanaPrincipal principal;
    private final JTextField campoTexto = new JTextField(15);

    public VentanaBuscarCliente(VentanaPrincipal principal, ClienteDAO dao){
        super(principal, "Buscar cliente", true);
        this.principal = principal;
        this.dao = dao;

        JPanel panel = new JPanel(new FlowLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        panel.add(new JLabel("Código, nombre o apellido:"));
        panel.add(campoTexto);

        JButton botonBuscar = new JButton("Buscar");
        botonBuscar.addActionListener(e -> buscar());

        setLayout(new BorderLayout());
        add(panel, BorderLayout.CENTER);
        add(botonBuscar, BorderLayout.SOUTH);
        pack();
        setLocationRelativeTo(principal);
    }

    private void buscar(){
        String texto = campoTexto.getText().trim();
        if (texto.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escribe un código, nombre o apellido.",
                    "Dato faltante", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            List<Cliente> resultado = dao.buscar(texto);
            principal.mostrarClientes(resultado);
            if (resultado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontraron clientes con: " + texto);
            }
            dispose();
        } catch (SQLException ex) {
            principal.mostrarError(ex);
        }
    }
}
