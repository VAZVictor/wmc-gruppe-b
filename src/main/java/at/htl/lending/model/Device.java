package at.htl.lending.model;

import at.htl.lending.dao.Entity;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

// TODO (Aufgabe 2): Validierung ergänzen -> name/type: @NotBlank, condition: @Min(1) @Max(5)
public record Device(
        Long id,
        @NotBlank
        String name,
        @NotBlank
        String type,
        @Min(1)
        @Max(5)
        int condition,
        String lentTo
) implements Entity<Device> {

    @Override
    public Device withId(long newId) {
        // TODO: neue Instanz mit newId, restliche Werte unverändert
        return new Device(newId, name, type, condition, lentTo);
    }

    public Device withLentTo(String pupil) {
        // TODO: neue Instanz mit pupil als lentTo
        return new Device(id, name, type, condition, pupil);
    }
}