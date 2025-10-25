package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.persisting.eventsourcing.Apply;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.ProjectDetails;
import io.fluxzero.todo.project.model.ProjectId;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record UpdateProject(@NotNull ProjectId projectId,
                            @NotNull @Valid ProjectDetails details) implements ProjectUpdate {

    @Apply
    Project apply(Project project) {
        return project.withDetails(details);
    }
}