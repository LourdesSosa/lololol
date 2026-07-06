package com.mycompany.recuprogra;

/*
Representa un testimonio protegido mediante el uso de un alias.
*/
public class TestimonioClasificado extends ArchivoExtraterrestre implements Informable {
    private String aliasTestigo;

    public TestimonioClasificado(String codigo, String agencia, NivelClasificacion clasificacion, String aliasTestigo) {
        super(codigo, agencia, clasificacion);
        
        if(aliasTestigo == null || aliasTestigo.isBlank()){
            System.out.println("Alias inválido.");
    }
        
        this.aliasTestigo = aliasTestigo;
    }

    
/*
Genera un informe técnico del registro.
@return informe generado.
 */
    @Override
    public String generarInforme() {

        return "Informe del testimonio "
                + getCodigo()
                + ": testigo identificado mediante el alias '"
                + aliasTestigo
                + "'.";
    }

    @Override
    public String toString() {
        return "TestimonioClasificado [codigo="
                + getCodigo()
                + ", agencia="
                + getAgenciaResponsable()
                + ", clasificacion="
                + getClasificacion()
                + ", aliasTestigo="
                + aliasTestigo
                + "]";
    }
    
/*
Intenta desclasificar el testimonio.
 Solo podrá desclasificarse cuando su nivel de clasificación actual sea RESERVADO.
@return mensaje indicando el resultado del proceso de desclasificación.
*/
    @Override
    public String desclasificar(){

    if(getClasificacion()==NivelClasificacion.PUBLICO){
        return "El archivo ya es público.";
    }

    if(getClasificacion()==NivelClasificacion.RESERVADO){setClasificacion(NivelClasificacion.PUBLICO);
        return "El testimonio "
                + getCodigo()
                + " fue desclasificado.";
    }
        return "El testimonio "
            + getCodigo()
            + " no pudo desclasificarse.";
    }
}