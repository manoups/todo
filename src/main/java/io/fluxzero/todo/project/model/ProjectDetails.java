package io.fluxzero.todo.project.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record ProjectDetails(@NotBlank String name,
                             @Size(max = 1000) String description) {
}
