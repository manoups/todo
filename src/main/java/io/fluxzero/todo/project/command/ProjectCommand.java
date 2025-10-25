package io.fluxzero.todo.project.command;

import io.fluxzero.todo.project.model.ProjectId;
import jakarta.validation.constraints.NotNull;

public interface ProjectCommand {
    @NotNull
    ProjectId projectId();
}