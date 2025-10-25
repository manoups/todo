package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.modeling.AssertLegal;
import io.fluxzero.sdk.persisting.eventsourcing.Apply;
import io.fluxzero.todo.project.ProjectErrors;
import io.fluxzero.todo.project.model.ProjectId;
import io.fluxzero.todo.project.model.Task;
import io.fluxzero.todo.project.model.TaskId;
import jakarta.validation.constraints.NotNull;

public record CancelTask(ProjectId projectId,
                         @NotNull TaskId taskId) implements TaskUpdate {

    @AssertLegal
    void assertNotCompleted(Task task) {
        if (task.completed()) {
            throw ProjectErrors.taskCompleted;
        }
    }

    @Apply
    Task delete(Task task) {
        return null;
    }
}
