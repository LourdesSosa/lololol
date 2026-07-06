package com.mycompany.recuprogra;
import java.util.Objects;

/*
Clase base que representa un archivo extraterrestre.
Cada archivo posee un código, una agencia responsable y un nivel de clasificación, el cual puede modificarse mediante el proceso de desclasificación.
 */
public abstract class ArchivoExtraterrestre {
    private String codigo;
    private String agenciaResponsable;
    private NivelClasificacion clasificacion;

    public ArchivoExtraterrestre(String codigo, String agenciaResponsable, NivelClasificacion clasificacion){
        if(codigo == null || codigo.isBlank()){System.out.println("El código no puede estar vacío."); 
        }
        if(agenciaResponsable == null ||  agenciaResponsable.isBlank()){System.out.println("La agencia no puede estar vacía.");
        }

        if(clasificacion == null){System.out.println("La clasificación no puede ser nula.");
        }
        
        this.codigo = codigo;
        this.agenciaResponsable = agenciaResponsable;
        this.clasificacion = clasificacion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getAgenciaResponsable() {
        return agenciaResponsable;
    }

    public NivelClasificacion getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(NivelClasificacion clasificacion) {
    if(clasificacion == null){System.out.println("Clasificación inválida.");
    }
    this.clasificacion = clasificacion;
}
    
    @Override
    public boolean equals(Object obj) {

        if (this == obj)
            return true;

        if (!(obj instanceof ArchivoExtraterrestre otro))
            return false;

        return codigo.equals(otro.codigo)
                && agenciaResponsable.equals(otro.agenciaResponsable);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo, agenciaResponsable);
    }
    
    public abstract String desclasificar();
    
}