
package ventas.dao.impl;

import ventas.conexion.ConexionBD;
import ventas.dao.ClienteDAO;
import ventas.modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ClienteDAOImpl implements ClienteDAO {

    @Override
    public void agregar(Cliente cliente) throws SQLException {
        String sql = "{call sp_insertar_cliente(?,?,?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setString(1, cliente.getCodigo());
            cs.setString(2, cliente.getNombre());
            cs.setString(3, cliente.getApellido());
            cs.setString(4, cliente.getEmail());
            cs.setString(5, cliente.getTelefono());
            cs.execute();
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws SQLException {
        String sql = "{call sp_actualizar_cliente(?,?,?,?,?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setString(1, cliente.getCodigo());
            cs.setString(2, cliente.getNombre());
            cs.setString(3, cliente.getApellido());
            cs.setString(4, cliente.getEmail());
            cs.setString(5, cliente.getTelefono());
            cs.execute();
        }
    }

    @Override
    public void eliminar(String codigo) throws SQLException {
        String sql = "{call sp_eliminar_cliente(?)}";
        try (Connection con = ConexionBD.obtenerConexion();
             CallableStatement cs = con.prepareCall(sql)) {
            cs.setString(1, codigo);
            cs.execute();
        }
    }

    @Override
    public Optional<Cliente> buscarPorCodigo(String codigo) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE codigo = ?";
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, codigo);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return Optional.of(mapear(rs));
            }
        }
        return Optional.empty();
    }

    @Override
    public List<Cliente> buscar(String texto) throws SQLException {
        String sql = "SELECT * FROM clientes WHERE codigo = ? OR nombre = ? OR apellido = ?";
        List<Cliente> resultado = new ArrayList<>();
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, texto);
            ps.setString(2, texto);
            ps.setString(3, texto);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) resultado.add(mapear(rs));
            }
        }
        return resultado;
    }

    @Override
    public List<Cliente> listarTodos() throws SQLException {
        String sql = "SELECT * FROM clientes ORDER BY codigo";
        List<Cliente> resultado = new ArrayList<>();
        try (Connection con = ConexionBD.obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) resultado.add(mapear(rs));
        }
        return resultado;
    }

    private Cliente mapear(ResultSet rs) throws SQLException {
        return new Cliente(
                rs.getString("codigo"),
                rs.getString("nombre"),
                rs.getString("apellido"),
                rs.getString("email"),
                rs.getString("telefono"),
                rs.getDate("fecha_registro").toLocalDate()
        );
    }
}
