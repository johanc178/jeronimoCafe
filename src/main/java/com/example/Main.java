package com.example;

public class Main {
    public static void main(String[] args) {
        Cafe cafe1 = new Cafe ("Cafe de Antioquia", "Antioquia", 10000.0, 2.0);
        Cafe cafe2 = new Cafe ("Cafe de Caldas", "Caldas", 12000.0, 1.5);
        Cafe cafe3 = new Cafe ("Cafe de Nariño", "Nariño", 15000.0, 1.0);
        
        cafe1.mostrarInformacion();
        cafe1.calcularPrecioTotal();
        cafe1.actualizarCantidad(3);

        cafe2.mostrarInformacion();
        cafe2.calcularPrecioTotal();
        cafe2.actualizarCantidad(4);

        cafe3.mostrarInformacion();
        cafe3.calcularPrecioTotal();
        cafe3.actualizarCantidad(5);


    }

}