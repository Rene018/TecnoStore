package controlador;

import Modelo.Celular;
import Persistencia.CelularDAO;
import Persistencia.CelularDAOImpl;
import java.util.List;

public class GestionarCelularImpl implements GestionarCelular {

    private CelularDAO celularDAO = new CelularDAOImpl();

    @Override
    public void registrarCelular(Celular celular) {

        if (celular.getMarca().isEmpty()
                || celular.getModelo().isEmpty()
                || celular.getSistemaOperativo().isEmpty()
                || celular.getPrecio() <= 0
                || celular.getStock() < 0) {

            System.out.println("Todos los campos son obligatorios y deben ser válidos");
        } else {
            celularDAO.registrar(celular);
        }
    }

    @Override
    public void eliminarCelular(Celular celular) {

        Celular c = celularDAO.buscarPorId(celular.getId());

        if (c == null) {
            System.out.println("El celular no existe");
        } else {
            celularDAO.eliminar(celular.getId());
        }
    }

    @Override
    public void actualizarCelular(Celular celular) {

        Celular c = celularDAO.buscarPorId(celular.getId());

        if (c == null) {
            System.out.println("El celular no existe");
        } else {
            celularDAO.actualizar(celular);
        }
    }

    @Override
    public Celular buscarCelular(int celular) {

        Celular c = celularDAO.buscarPorId(celular);

        if (c == null) {
            System.out.println("El celular no existe");
        } else {
            return c;
        }

        return null;
    }

    @Override
    public List<Celular> listarCelular() {

        List<Celular> celulares = celularDAO.listar();

        if (celulares.isEmpty()) {
            System.out.println("No hay celulares para mostrar");
        } else {
            return celulares;
        }

        return null;
    }
}
