
package ventas.app;

import ventas.dao.ClienteDAO;
import ventas.dao.fabrica.DAOFactory;
import ventas.modelo.Cliente;
import ventas.vista.VentanaPrincipal;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class Main {

    public static void main(String[] args){
        ClienteDAO dao = DAOFactory.obtenerClienteDAO();

        // 1. Agregar clientes a una lista de clientes y darlos de alta si la tabla está vacía.
        List<Cliente> clientesIniciales = List.of(
                Cliente.nuevo("C001", "Laura", "Torres", "laura.torres@correo.com", "987654321"),
                Cliente.nuevo("C002", "Carlos", "Ramos", "carlos.ramos@correo.com", "987654322"),
                Cliente.nuevo("C003", "Diana", "Vega", "diana.vega@correo.com", "987654323"),
                Cliente.nuevo("C004", "Jorge", "Ospino", "jorge.ospino@correo.com", "987654324")
        );

        try {
            if (dao.listarTodos().isEmpty()) {
                for (Cliente c : clientesIniciales) {
                    dao.agregar(c);
                }
                System.out.println("Clientes iniciales cargados: " + clientesIniciales.size());
            } else {
                System.out.println("La tabla ya tiene datos, no se cargan clientes iniciales.");
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "No se pudo conectar a la base de datos 'ventas'.\n" +
                    "Verifica que MySQL esté corriendo y que ejecutaste ventas.sql.\n\n" + ex.getMessage(),
                    "Error de conexión", JOptionPane.ERROR_MESSAGE);
            return;
        }

        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
