package com.clases;
import java.util.ArrayList;

public class TiendaElectronica {
    ArrayList<ProductoElectrodomestico> listaDeProductos = new ArrayList<>();

    // Agregar un producto al inventario.
    public void agregarProducto(ProductoElectrodomestico producto) {
        listaDeProductos.add(producto);
    }

    // Mostrar todos los productos disponibles 
    public void printAllProducts() {
        for (ProductoElectrodomestico producto : listaDeProductos) {
            producto.mostrarInformacion();
            System.out.println("---");
        }
    }


    // Buscar un producto por su nombre
    public void buscarProducto(String nombre) {
    System.out.println();
    System.out.println("Producto encontrado:");
    for (ProductoElectrodomestico producto : listaDeProductos) {
        if (producto.nombre.equals(nombre)) {
            producto.mostrarInformacion();
        }
    }
}

    // Realizar una venta, que reduce la cantidad disponible del producto vendido. 
    public void venta(ProductoElectrodomestico producto, int venta) {
        if (venta < producto.cantidadDisponible){
            producto.cantidadDisponible -= venta;
            System.out.println();
            System.out.println("Se realizó un total de " + venta +" Compra(s). Cantidad disponible actual: " + producto.cantidadDisponible);
        }
        // Si la cantidadDisponible del producto ha llegado a cero no reducir la cantidad pero mostrar un mensaje con “Producto agotado”.
        else{
            System.out.println("Producto agotado");
        }
    }
}