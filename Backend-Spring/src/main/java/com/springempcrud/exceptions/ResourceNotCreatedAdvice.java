package com.springempcrud.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

/**
 * ResourceNotCreatedAdvice
 * Permite que Spring MVC interprete el error particular como un HTTP 409 en este caso
 */
@ControllerAdvice
public class ResourceNotCreatedAdvice {
    @ResponseBody
    @ExceptionHandler(ResourceNotCreatedUpdatedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    String resourceNotFoundHandler(ResourceNotCreatedUpdatedException ex){
        return ex.getMessage();
    }
}
