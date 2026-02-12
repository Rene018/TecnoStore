package Modelo;

public class FactoryCelular {

    public static Celular crearCelular(
            String marca,
            String modelo,
            Gama gama,
            int stock,
            int precio,
            String sistemaOp
    ) {
        return new Celular(
                marca,
                modelo,
                precio,
                stock,
                sistemaOp,
                gama
        );
    }
}
