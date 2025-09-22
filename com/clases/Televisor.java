package com.clases;

public class Televisor extends ProductoElectrodomestico {
    public int tamañoPantalla;
    public int resolucion;
    public String tipoPantalla;

    public Televisor(String nombre, int precio, int cantidadDisponible, int tamañoPantalla, int resolucion, String tipoPantalla) {
        super(nombre, precio, cantidadDisponible); 
        this.tamañoPantalla = tamañoPantalla;
        this.resolucion = resolucion;
        this.tipoPantalla = tipoPantalla;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Tamaño de Pantalla: " + tamañoPantalla);
        System.out.println("Resolucion: " + resolucion);
        System.out.println("Tipo de Pantalla: " + tipoPantalla);
    }
}