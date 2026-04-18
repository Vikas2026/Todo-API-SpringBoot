package com.todo.api.Exception;

public class InvalidStatusException extends RuntimeException{

	public InvalidStatusException(String message) {
        super(message);
    }
}
