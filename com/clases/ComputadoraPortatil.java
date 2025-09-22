package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico{
    public String marca;
    public int memoriaRAM;
    public int numeroSerie;
    public String color;

    // Constructor
    public ComputadoraPortatil(String nombre, int precio, int cantidadDisponible, String marca, int memoriaRAM, int numeroSerie, String color) {
        super(nombre, precio, cantidadDisponible); 
        this.marca = marca;
        this.memoriaRAM = memoriaRAM;
        this.numeroSerie = numeroSerie;
        this.color = color;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion(); 
        System.out.println("Marca: " + marca);
        System.out.println("Memoria RAM: " + memoriaRAM + "GB");
        System.out.println("Número de Serie: " + numeroSerie);
        System.out.println("Color: " + color);
        System.out.println();
    }
}
