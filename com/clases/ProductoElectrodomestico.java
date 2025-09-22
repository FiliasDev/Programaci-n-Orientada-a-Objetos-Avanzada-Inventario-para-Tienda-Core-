package com.clases;

public class ProductoElectrodomestico {

    //Atributos
    public String nombre;
    public int precio;
    public int cantidadDisponible;

    // Constructor 1: Inicializa los tres atributos
    public ProductoElectrodomestico(String nombre, int precio, int cantidadDisponible) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = cantidadDisponible;
    }

    // Constructor 2: Inicializa solo nombre y precio
    public ProductoElectrodomestico(String nombre, int precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidadDisponible = 0;
    }

    // G E T T E R S  Y  S E T T E R S
    // Getter
    public String getNombre() {
        return this.nombre; 
    }

    // Setter
    public void setNombre(String nombre) {
        this.nombre = nombre; 
    }

    // Getter
    public int getPrecio() {
        return this.precio; 
    }

    // Setter
    public void setPrecio(int precio) {
        this.precio = precio; 
    }

    // Getter
    public int getCantidadDisponible() {
        return this.cantidadDisponible; 
    }

    // Setter
    public void setCantidadDisponible(int cantidadDisponible) {
        this.cantidadDisponible = cantidadDisponible; 
    }

    // Mostrar Información
    public void mostrarInformacion() {
        System.out.println();
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: " + precio);
        System.out.println("Cantidad disponible: " + cantidadDisponible);
    }
}

