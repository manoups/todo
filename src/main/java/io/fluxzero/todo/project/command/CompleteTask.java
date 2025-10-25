package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.persisting.eventsourcing.Apply;
import io.fluxzero.todo.project.model.ProjectId;
import io.fluxzero.todo.project.model.Task;
import io.fluxzero.todo.project.model.TaskId;
import jakarta.validation.constraints.NotNull;

public record CompleteTask(ProjectId projectId,
                         @NotNull TaskId taskId) implements TaskUpdate {

    @Apply
    Task complete(Task task) {
        return task.withCompleted(true);
    }
}
