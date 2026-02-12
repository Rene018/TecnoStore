
package controlador;


import Modelo.Cliente;
import java.util.List;

public interface GestionarCliente {

    public void registrarCliente(Cliente cliente);

    public void eliminarCliente(Cliente cliente);

    public void actualizarCliente(Cliente cliente);

    public Cliente buscarCliente(int cliente);

    public List<Cliente> listarCliente();

}
