package com.mycompany.recuprogra;

/*
Representa una evidencia técnica obtenida durante investigaciones de fenómenos extraterrestres
Toda evidencia tecnica puede ser analizada
*/
public abstract class EvidenciaTecnica extends ArchivoExtraterrestre implements Analizable {
    private String fechaObtencion;
    private int confiabilidad;
    private static final int CONFIABILIDAD_MINIMA = 0;
    private static final int CONFIABILIDAD_MAXIMA = 100;
    private static final int CONFIABILIDAD_DESCLASIFICAR = 80;
    
    public EvidenciaTecnica(String codigo, String agenciaResponsable, NivelClasificacion clasificacion, String fechaObtencion, int confiabilidad){
        super(codigo, agenciaResponsable, clasificacion);

        if(confiabilidad < CONFIABILIDAD_MINIMA || confiabilidad > CONFIABILIDAD_MAXIMA){System.out.println("La confiabilidad debe estar entre "
            + CONFIABILIDAD_MINIMA
            + " y "
            + CONFIABILIDAD_MAXIMA);
    }
                
        if(fechaObtencion == null || fechaObtencion.isBlank()){
            System.out.println("Fecha inválida.");
    }
        this.fechaObtencion = fechaObtencion;
        this.confiabilidad = confiabilidad;
    }

    public String getFechaObtencion() {
        return fechaObtencion;
    }

    public int getConfiabilidad() {
        return confiabilidad;
    }

    /*
    Analiza la evidencia tecnica
    @return mensaje indicando el resultado del analisis
    */
    @Override
    public String analizar() {
        return "Se analizo la evidencia "
                + getCodigo()
                + " con un nivel de confiabilidad de "
                + confiabilidad
                + "%.";
    }
    
/*
Intenta desclasificar una evidencia técnica.
La desclasificación solo es posible cuando el nivel de confiabilidad es mayor o igual a 80.
@return mensaje indicando si la evidencia fue desclasificada o no.
*/
    @Override
    public String desclasificar() {

    if(getClasificacion() == NivelClasificacion.PUBLICO){
        return "El archivo " + getCodigo() + " ya es público.";
    }

    if(confiabilidad >= CONFIABILIDAD_DESCLASIFICAR){setClasificacion(NivelClasificacion.PUBLICO);
        return "La evidencia "
                + getCodigo()
                + " fue desclasificada.";
    }

        return "La evidencia "
            + getCodigo()
            + " no pudo desclasificarse.";
    }
    
}