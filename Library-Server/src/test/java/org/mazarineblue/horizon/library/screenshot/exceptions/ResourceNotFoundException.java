package org.mazarineblue.horizon.library.screenshot.exceptions;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String resource) {
        super("Resource: " + resource);
    }
    public ResourceNotFoundException(String resource, Throwable cause) {
        super("Resource: " + resource, cause);
    }
}
