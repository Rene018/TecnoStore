package Modelo;

import java.util.ArrayList;
import java.util.List;

public class Venta {

    private int id;
    private Cliente cliente;
    private String fecha;
    private double total;

    private List<ItemVenta> items;

    // Constructor vacío
    public Venta() {
        items = new ArrayList<>();
    }

    // Constructor sin total (porque se calcula solo)
    public Venta(Cliente cliente, String fecha) {
        this.cliente = cliente;
        this.fecha = fecha;
        this.items = new ArrayList<>();
    }

    // ================= GETTERS Y SETTERS =================

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public List<ItemVenta> getItems() {
        return items;
    }

    // ================= LÓGICA =================

    public void agregarItem(ItemVenta item) {
        if (item != null) {
            items.add(item);
            calcularTotal();
        }
    }

    public void calcularTotal() {
        total = 0;
        for (ItemVenta item : items) {
            total += item.getSubtotal();
        }
    }

    @Override
    public String toString() {

        StringBuilder detalle = new StringBuilder();

        for (ItemVenta item : items) {
            detalle.append("\n   ").append(item.toString());
        }

        return "id=" + id +
                ", cliente=" + (cliente != null ? cliente.getNombre() : "null") +
                ", fecha='" + fecha + '\'' +
                ", total=" + total +
                ", items=" + detalle;
    }
}
