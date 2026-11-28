package at.htl.lending.service;

public class DeviceNotFoundException extends RuntimeException {
    public DeviceNotFoundException(long id) {
        super("Device " + id + " not found");
        // TODO (Aufgabe 3): Meldung exakt "Device <id> not found"
    }
}