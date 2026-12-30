package com.example.project.exception;

public class NoSuchProductExistException extends Exception{
	public NoSuchProductExistException(String message) {
		super(message);
	}
}
