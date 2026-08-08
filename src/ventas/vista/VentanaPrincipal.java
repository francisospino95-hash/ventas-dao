
package ventas.vista;

import ventas.dao.ClienteDAO;
import ventas.dao.fabrica.DAOFactory;
import ventas.modelo.Cliente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class VentanaPrincipal extends JFrame {

    private final ClienteDAO dao = DAOFactory.obtenerClienteDAO();
    private final DefaultTableModel modeloTabla;
    private final JTable tabla;

    public VentanaPrincipal(){
        super("Ventas - Mantenimiento de Clientes");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 450);
        setLocationRelativeTo(null);

        modeloTabla = new DefaultTableModel(
                new Object[]{"Código", "Nombre", "Apellido", "Email", "Teléfono", "Fecha registro"}, 0){
            @Override
            public boolean isCellEditable(int row, int column){ return false; }
        };
        tabla = new JTable(modeloTabla);
        add(new JScrollPane(tabla), BorderLayout.CENTER);

        setJMenuBar(crearMenu());
        refrescarTabla();
    }

    private JMenuBar crearMenu(){
        JMenuBar menuBar = new JMenuBar();
        JMenu menuClientes = new JMenu("Clientes");

        JMenuItem itemAgregar = new JMenuItem("Agregar");
        itemAgregar.addActionListener(e -> new VentanaAgregarCliente(this, dao).setVisible(true));

        JMenuItem itemEliminar = new JMenuItem("Eliminar");
        itemEliminar.addActionListener(e -> new VentanaEliminarCliente(this, dao).setVisible(true));

        JMenuItem itemActualizar = new JMenuItem("Actualizar");
        itemActualizar.addActionListener(e -> new VentanaActualizarCliente(this, dao).setVisible(true));

        JMenuItem itemBuscar = new JMenuItem("Buscar");
        itemBuscar.addActionListener(e -> new VentanaBuscarCliente(this, dao).setVisible(true));

        JMenuItem itemListarTodos = new JMenuItem("Listar todos");
        itemListarTodos.addActionListener(e -> refrescarTabla());

        menuClientes.add(itemAgregar);
        menuClientes.add(itemEliminar);
        menuClientes.add(itemActualizar);
        menuClientes.add(itemBuscar);
        menuClientes.addSeparator();
        menuClientes.add(itemListarTodos);

        menuBar.add(menuClientes);
        return menuBar;
    }

    /** Vuelve a cargar la tabla desde la base de datos. Los diálogos hijos la llaman tras cada operación. */
    public void refrescarTabla(){
        try {
            mostrarClientes(dao.listarTodos());
        } catch (SQLException ex) {
            mostrarError(ex);
        }
    }

    public void mostrarClientes(List<Cliente> clientes){
        modeloTabla.setRowCount(0);
        for (Cliente c : clientes) {
            modeloTabla.addRow(new Object[]{
                    c.getCodigo(), c.getNombre(), c.getApellido(),
                    c.getEmail(), c.getTelefono(), c.getFechaRegistro()
            });
        }
    }

    public void mostrarError(SQLException ex){
        JOptionPane.showMessageDialog(this, "Error de base de datos: " + ex.getMessage(),
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
