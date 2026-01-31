package com.shopping.backend.exceptions;

public class AlreadyExistsException extends RuntimeException
{
    public AlreadyExistsException(String message)
    {
        super(message);
    }

}
