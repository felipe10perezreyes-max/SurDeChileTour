package com.surdechiletour;

public class PaseoLacustre extends ServicioTuristico {
    private String tipoEmbarcacion;

    public PaseoLacustre(String nombre, double duracionHoras, String tipoEmbarcacion) {
        super(nombre, duracionHoras);
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    public String getTipoEmbarcacion() {
        return tipoEmbarcacion;
    }

    public void setTipoEmbarcacion(String tipoEmbarcacion) {
        this.tipoEmbarcacion = tipoEmbarcacion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Paseo Lacustre] Servicio: " + getNombre()
                + " | Duración: " + getDuracionHoras() + " hrs"
                + " | Embarcación: " + tipoEmbarcacion);
    }

    @Override
    public String toString() {
        return "[Paseo Lacustre] " + super.toString() + " | Embarcación: " + tipoEmbarcacion;
    }
}
