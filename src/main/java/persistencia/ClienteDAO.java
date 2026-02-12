
package persistencia;

import Modelo.Cliente;
import java.util.List;

public interface ClienteDAO {

    public void registrar(Cliente cliente);

    public void eliminar(Cliente cliente);

    public void actualizar(Cliente cliente);

    public Cliente buscar(int cliente);

    public List<Cliente> listar();

}
