package com.example;

public class Cafe {
    private String nombre;
    private String region;
    private Double precioPorKilo;
    private Double cantidadEnKilo;

    public Cafe(String nombre, String region, Double precioPorKilo, Double cantidadEnKilo) {
        this.nombre = nombre;
        this.region = region;
        this.precioPorKilo = precioPorKilo;
        this.cantidadEnKilo = cantidadEnKilo;
    }

    public void mostrarInformacion() {
        System.out.println("Nombre:" + nombre);
        System.out.println("Region: " + region);
        System.out.println("Precio por Kilo: " + precioPorKilo);
        System.out.println("Cantidad en Kilo: " + cantidadEnKilo);
    }

    public void calcularPrecioTotal() {
        double precioTotal = precioPorKilo * cantidadEnKilo;
        System.out.println("Precio total: " + precioTotal);
    }

    public void actualizarCantidad(float nuevaCantidad){
         this.cantidadEnKilo = precioPorKilo * cantidadEnKilo;
         System.out.println("Cantidad actualizada a: " + cantidadEnKilo + " Kilos" );
    }

}
