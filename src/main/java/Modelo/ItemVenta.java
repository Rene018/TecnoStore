package Modelo;

public class ItemVenta {

    private int id;
    private Venta venta;
    private Celular celular;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;

    // Constructor vacío
    public ItemVenta() {
    }

    // Constructor recomendado
    public ItemVenta(Venta venta, Celular celular, int cantidad) {
        this.venta = venta;
        this.celular = celular;
        this.cantidad = cantidad;

        if (celular != null) {
            this.precioUnitario = celular.getPrecio();
        }

        calcularSubtotal();
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public Celular getCelular() {
        return celular;
    }

    public void setCelular(Celular celular) {
        this.celular = celular;

        if (celular != null) {
            this.precioUnitario = celular.getPrecio();
            calcularSubtotal();
        }
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
        calcularSubtotal();
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precio) {
        this.precioUnitario = precio;
        calcularSubtotal();
    }

    public double getSubtotal() {
        return subtotal;
    }

       public void setSubtotal(double su) {
           this.subtotal=su;
    }

    public void calcularSubtotal() {
        this.subtotal = precioUnitario * cantidad;
    }

    @Override
    public String toString() {
        return "id=" + id +
                ", celular=" + (celular != null ? celular.getModelo() : "null") +
                ", precioUnitario=" + precioUnitario +
                ", cantidad=" + cantidad +
                ", subtotal=" + subtotal;
    }



}
