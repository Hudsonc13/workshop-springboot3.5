package com.study.hsn.Exceptions;



public class ResourceNotFoundException extends NullPointerException{

    public ResourceNotFoundException(Object id) {
        super("Recurso não encontrado:" + id);
    }
}
