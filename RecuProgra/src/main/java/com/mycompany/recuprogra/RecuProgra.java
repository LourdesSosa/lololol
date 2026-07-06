package com.mycompany.recuprogra;

import java.util.List;

public class RecuProgra{
public static void main(String[] args) {
        ArchivoDesclasificado archivo = new ArchivoDesclasificado("Proyecto Disclosure");
    try {
        archivo.agregarArchivo(new InformeAvistamiento("UAP-101", "AARO",
        NivelClasificacion.ULTRASECRETO, "14/07/2024", 92, "Desierto de Nevada"));
        archivo.agregarArchivo(new InformeAvistamiento("UAP-202", "NASA",
        NivelClasificacion.RESERVADO, "11/03/2022", 55, "Oceano Pacifico"));
        archivo.agregarArchivo(new RegistroSensores("SEN-205", "Fuerza Aerea",
        NivelClasificacion.RESERVADO, "03/09/2023", 78, 1420.5));
        archivo.agregarArchivo(new RegistroSensores("SEN-410", "AARO",
        NivelClasificacion.ULTRASECRETO, "21/02/2025", 96, 3150.8));
        archivo.agregarArchivo(new TestimonioClasificado("TES-308", "CIA",
        NivelClasificacion.RESERVADO, "Testigo Orion"));
        archivo.agregarArchivo(new TestimonioClasificado("TES-999", "NSA",
        NivelClasificacion.ULTRASECRETO, "Testigo Eclipse"));
        archivo.agregarArchivo(new InformeAvistamiento("UAP-101", "AARO",
        NivelClasificacion.RESERVADO, "10/10/2025", 65, "Roswell"));
    } catch (ArchivoDuplicadoException e) {
        System.out.println("No se pudo agregar el archivo: " + e.getMessage());
    }
        System.out.println("Archivos registrados:");
        mostrarArchivos(archivo.obtenerArchivos());
        System.out.println();
        System.out.println("Intentos de desclasificacion:");
        mostrarMensajes(archivo.desclasificarArchivos());
        System.out.println();
        System.out.println("Archivos luego del proceso:");
        mostrarArchivos(archivo.obtenerArchivos());
        System.out.println();
        System.out.println("Archivos PUBLICOS:");

        mostrarArchivos(archivo.filtrarPorClasificacion(NivelClasificacion.PUBLICO));
        System.out.println();
        System.out.println("Archivos ULTRASECRETOS:");

        mostrarArchivos(archivo.filtrarPorClasificacion(NivelClasificacion.ULTRASECRETO));
    }
    private static void mostrarArchivos(List<ArchivoExtraterrestre> archivos) {
        if (archivos.isEmpty()) {
            System.out.println("No hay archivos para mostrar.");
            return;
    }

        for (ArchivoExtraterrestre archivo : archivos) {
            System.out.println(archivo);
    }
    }
    
    private static void mostrarMensajes(List<String> mensajes) {
        if (mensajes.isEmpty()) {
            System.out.println("No hay mensajes para mostrar.");
            return;
    }

        for (String mensaje : mensajes) {
            System.out.println(mensaje);
    }
        
    }
}