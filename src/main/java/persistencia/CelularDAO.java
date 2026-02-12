package Persistencia;

import Modelo.Celular;
import java.util.List;

public interface CelularDAO {

    void registrar(Celular celular);

    void actualizar(Celular celular);

    void eliminar(int id);

    Celular buscarPorId(int id);

    List<Celular> listar();
}
