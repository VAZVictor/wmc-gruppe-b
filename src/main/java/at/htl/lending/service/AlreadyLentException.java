package at.htl.lending.service;

public class AlreadyLentException extends RuntimeException {
    public AlreadyLentException(long id) {
        super(String.format("Device %s is already lent", id));
        // TODO (Aufgabe 3): Meldung exakt "Device <id> is already lent"
    }
}