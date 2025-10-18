package com.springempcrud.exceptions;

/**
 * ResourceNotFoundException
 * Excepción específica para casos donde el recurso no se encuentra
 * */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resourceName, String id){
        super("No se existe el recurso " + resourceName + "  con identificador " + id);
    }
}
