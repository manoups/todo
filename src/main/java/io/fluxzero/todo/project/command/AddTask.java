package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.persisting.eventsourcing.Apply;
import io.fluxzero.todo.authentication.Sender;
import io.fluxzero.todo.project.model.ProjectId;
import io.fluxzero.todo.project.model.Task;
import io.fluxzero.todo.project.model.TaskDetails;
import io.fluxzero.todo.project.model.TaskId;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record AddTask(ProjectId projectId,
                      @NotNull TaskId taskId,
                      @NotNull @Valid TaskDetails details) implements ProjectUpdate {

    @Apply
    Task createTask(Sender sender) {
        return new Task(taskId, details, sender.userId(), false);
    }
}
