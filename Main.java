package com.surdechiletour;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();
        List<ServicioTuristico> servicios = gestor.cargarServicios();

        System.out.println("=== SERVICIOS TURÍSTICOS (SEMANA 7) ===");
        gestor.mostrarServicios(servicios);
    }
}
