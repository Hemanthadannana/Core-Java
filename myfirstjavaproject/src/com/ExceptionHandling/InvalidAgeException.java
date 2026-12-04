package com.ExceptionHandling;

public class InvalidAgeException extends RuntimeException {
	InvalidAgeException(String String) {
		super(String);
	}
}