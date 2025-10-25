package io.fluxzero.todo.project.query;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.tracking.handling.HandleQuery;
import io.fluxzero.sdk.tracking.handling.Request;
import io.fluxzero.todo.authentication.Sender;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.ProjectId;
import jakarta.validation.constraints.NotNull;

public record GetProject(@NotNull ProjectId projectId) implements Request<Project> {

    @HandleQuery
    Project handle(Sender sender) {
        return Fluxzero.search(Project.class)
                .match(projectId, "id")
                .match(sender.isAdmin() ? null : sender.userId(), "ownerId")
                .fetchFirstOrNull();
    }
}
