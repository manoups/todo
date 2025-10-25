package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.persisting.eventsourcing.Apply;
import io.fluxzero.todo.project.model.ProjectId;
import io.fluxzero.todo.project.model.Task;
import io.fluxzero.todo.project.model.TaskId;
import io.fluxzero.todo.user.api.UserId;
import jakarta.validation.constraints.NotNull;

public record AssignTask(ProjectId projectId,
                         @NotNull TaskId taskId,
                         @NotNull UserId newAssignee) implements TaskUpdate {

    @Apply
    Task assign(Task task) {
        return task.withAssignee(newAssignee);
    }
}
