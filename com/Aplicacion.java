package com;

import com.clases.TiendaElectronica;
import com.clases.Televisor;
import com.clases.ComputadoraPortatil;

public class Aplicacion {
    public static void main(String[] args) {
        // Crear la tienda
        TiendaElectronica tienda = new TiendaElectronica();

        // Instanciar productos
        Televisor tv = new Televisor("LG", 350000, 9, 55, 4, "O-LED");
        ComputadoraPortatil laptop = new ComputadoraPortatil("IDEAPAD Slim 3i", 449000, 6, "Lenovo", 8, 12345, "Plateado");
        ComputadoraPortatil laptop2 = new ComputadoraPortatil("Surface", 700000, 3, "Microsoft", 16, 12345, "Fucsia");

        // Agregar productos al inventario
        tienda.agregarProducto(tv);
        tienda.agregarProducto(laptop);
        tienda.agregarProducto(laptop2);

        // Realizar una venta
        tienda.venta(laptop, 2);

        // Mostrar productos disponibles
        tienda.printAllProducts();

        // Buscar un producto por nombre
        tienda.buscarProducto("IDEAPAD Slim 3i");
    }
}