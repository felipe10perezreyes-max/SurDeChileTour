package com.surdechiletour;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, double duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("[Excursión Cultural] Servicio: " + getNombre()
                + " | Duración: " + getDuracionHoras() + " hrs"
                + " | Lugar histórico: " + lugarHistorico);
    }

    @Override
    public String toString() {
        return "[Excursión Cultural] " + super.toString() + " | Lugar histórico: " + lugarHistorico;
    }
}
