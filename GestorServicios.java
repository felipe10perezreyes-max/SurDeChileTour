package com.surdechiletour;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {

    public List<ServicioTuristico> cargarServicios() {
        List<ServicioTuristico> listaServicios = new ArrayList<>();

        listaServicios.add(new RutaGastronomica("Sabores de Frutillar", 4.0, 3));
        listaServicios.add(new RutaGastronomica("Cocina Sureña Puerto Varas", 5.5, 4));
        listaServicios.add(new PaseoLacustre("Travesía Lago Llanquihue", 3.0, "Catamarán"));
        listaServicios.add(new PaseoLacustre("Navegación Santos Lugares", 6.0, "Lancha turística"));
        listaServicios.add(new ExcursionCultural("Colonización Alemana", 4.5, "Museo Colonial Alemán"));
        listaServicios.add(new ExcursionCultural("Patrimonio de Llanquihue", 3.5, "Estación y Muelle Histórico"));

        return listaServicios;
    }

    public void mostrarServicios(List<ServicioTuristico> servicios) {
        for (ServicioTuristico servicio : servicios) {
            servicio.mostrarInformacion();
        }
    }
}
