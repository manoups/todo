package io.fluxzero.todo.project;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.tracking.handling.HandleEvent;
import io.fluxzero.todo.project.command.AddTask;
import io.fluxzero.todo.project.command.CancelTask;
import io.fluxzero.todo.project.command.TaskUpdate;
import io.fluxzero.todo.project.model.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskIndexer {

    @HandleEvent
    void handle(AddTask event) {
        Fluxzero.index(Fluxzero.loadEntity(event.taskId()));
    }

    @HandleEvent
    void handle(TaskUpdate event) {
        Fluxzero.index(Fluxzero.loadEntity(event.taskId()));
    }

    @HandleEvent
    void handle(CancelTask event) {
        Fluxzero.deleteDocument(event.taskId(), Task.class);
    }
}