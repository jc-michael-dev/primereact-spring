package com.springempcrud.exceptions;

public class ResourceNotCreatedUpdatedException extends RuntimeException {
    public ResourceNotCreatedUpdatedException(String resourceName, String valorPrincipal){
        super("No fue agregado/modificado el recurso " + resourceName + " " + valorPrincipal);
    }
}
