package controlador;

import Modelo.Celular;
import java.util.List;

public interface GestionarCelular {

    void registrarCelular(Celular celular);

    void eliminarCelular(Celular celular);

    void actualizarCelular(Celular celular);

    Celular buscarCelular(int celular);

    List<Celular> listarCelular();
}
