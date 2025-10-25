package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.modeling.AssertLegal;
import io.fluxzero.sdk.modeling.EntityId;
import io.fluxzero.todo.authentication.Sender;
import io.fluxzero.todo.project.ProjectErrors;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.Task;
import io.fluxzero.todo.project.model.TaskId;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;

public interface TaskUpdate extends ProjectUpdate {
    @NotNull
    @EntityId
    TaskId taskId();

    @AssertLegal
    default void assertExists(@Nullable Task task) {
        if (task == null) {
            throw ProjectErrors.notFound;
        }
    }

    @Override
    default void assertAuthorized(Project project, Sender sender) {
        // no-op: overridden below for more specific check
    }

    @AssertLegal
    default void assertAuthorized(Project project, Task task, Sender sender) {
        if (!sender.isAuthorizedFor(project.ownerId())
                && !sender.isAuthorizedFor(task.assignee())) {
            throw ProjectErrors.unauthorized;
        }
    }
}
