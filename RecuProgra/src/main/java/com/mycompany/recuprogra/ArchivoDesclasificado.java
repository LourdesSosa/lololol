package com.mycompany.recuprogra;

import java.util.ArrayList;
import java.util.List;

/*
Administra la colección de archivos extraterrestres.
Permite registrar archivos, filtrarlos por nivel de clasificación e intentar desclasificarlos.
*/
public class ArchivoDesclasificado {
    private String nombre;
    private List<ArchivoExtraterrestre> archivos;

    public ArchivoDesclasificado(String nombre) {
        this.nombre = nombre;
        archivos = new ArrayList<>();
    }

/*
Agrega un archivo al sistema.
@param archivo archivo a registrar.
@throws ArchivoDuplicadoException si el archivo ya existe.
*/
    public void agregarArchivo(ArchivoExtraterrestre archivo) throws ArchivoDuplicadoException{
        if (archivo == null){
            System.out.println("El archivo no puede ser nulo.");
        }
        
        if (archivos.contains(archivo)) {
            throw new ArchivoDuplicadoException(
                             "Ya existe un archivo con codigo '"
                            + archivo.getCodigo()
                            + "' perteneciente a la agencia '"
                            + archivo.getAgenciaResponsable()
                            + "'.");
        }
        archivos.add(archivo);
    }

/*
Obtiene todos los archivos registrados.
@return lista de archivos.
*/
    public List<ArchivoExtraterrestre> obtenerArchivos() {
        return archivos;
    }
    
/*
Obtiene los archivos pertenecientes a un nivel de clasificación específico.
@param clasificacion clasificación buscada.
@return lista de archivos filtrados.
*/
    public List<ArchivoExtraterrestre> filtrarPorClasificacion(
            NivelClasificacion clasificacion) { List<ArchivoExtraterrestre> resultado = new ArrayList<>();

        for (ArchivoExtraterrestre archivo : archivos) {

            if (archivo.getClasificacion() == clasificacion) {
                resultado.add(archivo);
            }
        }

        return resultado;
    }
    
/*
Intenta desclasificar todos los archivos registrados en el sistema.
@return una lista con el resultado obtenido para cada intento de desclasificación.
*/
    public List<String> desclasificarArchivos(){List<String> mensajes = new ArrayList<>();
    for(ArchivoExtraterrestre archivo : archivos){mensajes.add(archivo.desclasificar());
    }
    return mensajes;
    }
}