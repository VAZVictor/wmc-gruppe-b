package at.htl.lending.model;

import jakarta.validation.constraints.NotBlank;

// TODO (Aufgabe 2): pupil mit @NotBlank validieren
public record LendRequest(@NotBlank String pupil) {
}