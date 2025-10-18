package com.springempcrud.exceptions;

/**
 * BadRequestException
 * Excepción específica para casos donde no se cumplen las precondiciones
 * */
public class BadRequestException extends RuntimeException {
    public BadRequestException(String resourceName){
        super("Los datos de " + resourceName + " son incorrectos");
    }
}
