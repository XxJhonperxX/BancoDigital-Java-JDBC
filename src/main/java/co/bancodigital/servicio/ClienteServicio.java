package co.bancodigital.servicio;

import co.bancodigital.dao.ClienteDAO;
import co.bancodigital.modelo.Cliente;

import java.sql.SQLException;
import java.util.List;

/**
 * Contiene validaciones basicas antes de acceder a la capa DAO.
 */
public class ClienteServicio {
    private final ClienteDAO clienteDAO;

    public ClienteServicio() {
        this.clienteDAO = new ClienteDAO();
    }

    public boolean registrar(Cliente cliente) throws SQLException {
        validarCliente(cliente);
        return clienteDAO.insertar(cliente);
    }

    public List<Cliente> listar() throws SQLException {
        return clienteDAO.consultarTodos();
    }

    public Cliente buscar(int id) throws SQLException {
        validarId(id);
        return clienteDAO.consultarPorId(id);
    }

    public boolean actualizar(int id, Cliente cliente) throws SQLException {
        validarId(id);
        validarCliente(cliente);
        return clienteDAO.actualizar(id, cliente);
    }

    public boolean eliminar(int id) throws SQLException {
        validarId(id);
        return clienteDAO.eliminar(id);
    }

    private void validarCliente(Cliente cliente) {
        if (cliente == null
                || estaVacio(cliente.getNombres())
                || estaVacio(cliente.getApellidos())
                || estaVacio(cliente.getDocumento())
                || estaVacio(cliente.getCorreo())
                || estaVacio(cliente.getTelefono())) {
            throw new IllegalArgumentException("Todos los campos son obligatorios.");
        }
        if (!cliente.getCorreo().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException("El correo electronico no tiene un formato valido.");
        }
    }

    private boolean estaVacio(String valor) {
        return valor == null || valor.trim().isEmpty();
    }

    private void validarId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException("El ID debe ser un numero positivo.");
        }
    }
}
