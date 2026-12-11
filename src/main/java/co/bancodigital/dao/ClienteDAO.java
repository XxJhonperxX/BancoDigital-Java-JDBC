package co.bancodigital.dao;

import co.bancodigital.conexion.ConexionBD;
import co.bancodigital.modelo.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de clientes. Todas las consultas usan PreparedStatement.
 */
public class ClienteDAO {

    public boolean insertar(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO clientes (nombres, apellidos, documento, correo, telefono) VALUES (?, ?, ?, ?, ?)";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarDatos(sentencia, cliente);
            return sentencia.executeUpdate() == 1;
        }
    }

    public List<Cliente> consultarTodos() throws SQLException {
        String sql = "SELECT id, nombres, apellidos, documento, correo, telefono FROM clientes ORDER BY id";
        List<Cliente> clientes = new ArrayList<>();
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                clientes.add(mapearCliente(resultado));
            }
        }
        return clientes;
    }

    public Cliente consultarPorId(int id) throws SQLException {
        String sql = "SELECT id, nombres, apellidos, documento, correo, telefono FROM clientes WHERE id = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            try (ResultSet resultado = sentencia.executeQuery()) {
                return resultado.next() ? mapearCliente(resultado) : null;
            }
        }
    }

    public boolean actualizar(int id, Cliente cliente) throws SQLException {
        String sql = "UPDATE clientes SET nombres = ?, apellidos = ?, documento = ?, correo = ?, telefono = ? WHERE id = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            asignarDatos(sentencia, cliente);
            sentencia.setInt(6, id);
            return sentencia.executeUpdate() == 1;
        }
    }

    public boolean eliminar(int id) throws SQLException {
        String sql = "DELETE FROM clientes WHERE id = ?";
        try (Connection conexion = ConexionBD.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setInt(1, id);
            return sentencia.executeUpdate() == 1;
        }
    }

    private void asignarDatos(PreparedStatement sentencia, Cliente cliente) throws SQLException {
        sentencia.setString(1, cliente.getNombres());
        sentencia.setString(2, cliente.getApellidos());
        sentencia.setString(3, cliente.getDocumento());
        sentencia.setString(4, cliente.getCorreo());
        sentencia.setString(5, cliente.getTelefono());
    }

    private Cliente mapearCliente(ResultSet resultado) throws SQLException {
        return new Cliente(
                resultado.getInt("id"),
                resultado.getString("nombres"),
                resultado.getString("apellidos"),
                resultado.getString("documento"),
                resultado.getString("correo"),
                resultado.getString("telefono")
        );
    }
}
