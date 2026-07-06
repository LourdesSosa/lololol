package com.mycompany.recuprogra;

/*
 Representa una evidencia obtenida mediante sensores especializados.
 Puede analizarse y generar informes técnicos.
 */
public class RegistroSensores extends EvidenciaTecnica implements Informable {
    private double frecuenciaDetectada;

    public RegistroSensores(String codigo, String agencia, NivelClasificacion clasificacion, String fecha, int confiabilidad, double frecuenciaDetectada){
        super(codigo, agencia, clasificacion, fecha, confiabilidad);
        
        if(frecuenciaDetectada <= 0){
            System.out.println("La frecuencia debe ser mayor que cero.");
    }
        
        this.frecuenciaDetectada = frecuenciaDetectada;
    }

/*
Genera un informe técnico del registro.
@return informe generado.
 */
    @Override
    public String generarInforme() {
        return "Informe tecnico del registro "
                + getCodigo()
                + ": frecuencia detectada "
                + frecuenciaDetectada
                + " MHz.";
    }

    @Override
    public String toString() {
        return "RegistroSensor [codigo="
                + getCodigo()
                + ", agencia="
                + getAgenciaResponsable()
                + ", clasificacion="
                + getClasificacion()
                + ", fechaObtencion="
                + getFechaObtencion()
                + ", confiabilidad="
                + getConfiabilidad()
                + ", frecuenciaDetectada="
                + frecuenciaDetectada
                + " MHz]";
    }
}