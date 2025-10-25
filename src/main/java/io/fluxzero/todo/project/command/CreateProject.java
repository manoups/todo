package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.modeling.AssertLegal;
import io.fluxzero.sdk.persisting.eventsourcing.Apply;
import io.fluxzero.todo.authentication.RequiresRole;
import io.fluxzero.todo.authentication.Role;
import io.fluxzero.todo.authentication.Sender;
import io.fluxzero.todo.project.ProjectErrors;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.ProjectDetails;
import io.fluxzero.todo.project.model.ProjectId;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

import java.util.List;

@RequiresRole(Role.MANAGER)
public record CreateProject(@NotNull ProjectId projectId,
                            @NotNull @Valid ProjectDetails details) implements ProjectCommand {

    @AssertLegal
    void assertNew(Project project) {
            throw ProjectErrors.alreadyExists;
    }

    @Apply
    Project create(Sender sender) {
        return new Project(projectId, details, sender.userId(), List.of());
    }
}
