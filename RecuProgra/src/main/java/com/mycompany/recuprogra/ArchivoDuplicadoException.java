package com.mycompany.recuprogra;

/*
Excepción lanzada cuando se intenta registrar un archivo que ya existe en el sistema.
*/
public class ArchivoDuplicadoException extends Exception {
/*
Crea una excepción con un mensaje descriptivo.
@param mensaje detalle del error.
 */
    public ArchivoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}