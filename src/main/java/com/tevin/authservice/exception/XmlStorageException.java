package com.tevin.authservice.exception;

/**
 * Custom exception for XML persistence failures.
 * Improves readability and separation of concerns.
 */
public class XmlStorageException extends RuntimeException {

    public XmlStorageException(String message, Throwable cause) {
        super(message, cause);
    }
}