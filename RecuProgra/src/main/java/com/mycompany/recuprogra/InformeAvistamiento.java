package com.mycompany.recuprogra;

/*
Representa un informe de avistamiento de un fenómenoo extraterrestre
*/
public class InformeAvistamiento extends EvidenciaTecnica {

    private String ubicacion;

    public InformeAvistamiento(String codigo, String agencia, NivelClasificacion clasificacion, String fecha, int confiabilidad, String ubicacion){
        super(codigo, agencia, clasificacion, fecha, confiabilidad);
        this.ubicacion = ubicacion;
    }

    @Override
    public String toString() {
        return "InformeAvistamiento [codigo="
                + getCodigo()
                + ", agencia="
                + getAgenciaResponsable()
                + ", clasificacion="
                + getClasificacion()
                + ", fechaObtencion="
                + getFechaObtencion()
                + ", confiabilidad="
                + getConfiabilidad()
                + ", ubicacion="
                + ubicacion
                + "]";
    }
}