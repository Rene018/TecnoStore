package controlador;

import Modelo.Cliente;
import java.util.List;
import persistencia.ClienteDAO;
import persistencia.ClienteDAOImpl;

public class GestrionarCliente implements GestionarCliente {

    private ClienteDAO clienteDAO = new ClienteDAOImpl();

    @Override
    public void registrarCliente(Cliente cliente) {
        if (cliente.getNombre().isEmpty() || cliente.getCorreo().isEmpty()
                || cliente.getIdentificacion().isEmpty() || cliente.getTelefono().isEmpty()) {
            System.out.println("Todos los campos son obligatorios");
        } else {
            clienteDAO.registrar(cliente);
        }

    }

    @Override
    public void eliminarCliente(Cliente cliente) {
        clienteDAO.eliminar(cliente);
    }

    @Override
    public void actualizarCliente(Cliente cliente) {
        clienteDAO.actualizar(cliente);
    }

    @Override
    public Cliente buscarCliente(int cliente) {
        return clienteDAO.buscar(cliente);

    }

    @Override
    public List<Cliente> listarCliente() {
        List clientes = clienteDAO.listar();
        if (!clientes.isEmpty()) {
          return clientes;
        }
        return null;
    }
}
