package io.fluxzero.todo.project.model;

import jakarta.validation.constraints.NotBlank;

import java.time.Duration;
import java.time.Instant;

public record TaskDetails(@NotBlank String name, Duration deadline) {
}
