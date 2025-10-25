package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.modeling.AssertLegal;
import io.fluxzero.todo.authentication.Sender;
import io.fluxzero.todo.project.ProjectErrors;
import io.fluxzero.todo.project.model.Project;
import jakarta.annotation.Nullable;

public interface ProjectUpdate extends ProjectCommand {

    @AssertLegal
    default void assertExists(@Nullable Project project) {
        if (project == null) {
            throw ProjectErrors.notFound;
        }
    }

    @AssertLegal
    default void assertAuthorized(Project project, Sender sender) {
        if (!sender.isAuthorizedFor(project.ownerId())) {
            throw ProjectErrors.unauthorized;
        }
    }
}
