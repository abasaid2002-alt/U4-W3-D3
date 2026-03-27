package abanobsaid.exceptions;

public class NotFoundException extends RuntimeException {
    public NotFoundException(String entityName, long id) {
        super(entityName + " con id " + id + " non trovato");
    }
}