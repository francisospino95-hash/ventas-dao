
package ventas.dao;

import ventas.modelo.Cliente;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ClienteDAO {
    void agregar(Cliente cliente) throws SQLException;
    void actualizar(Cliente cliente) throws SQLException;
    void eliminar(String codigo) throws SQLException;
    Optional<Cliente> buscarPorCodigo(String codigo) throws SQLException;
    List<Cliente> buscar(String texto) throws SQLException;
    List<Cliente> listarTodos() throws SQLException;
}
