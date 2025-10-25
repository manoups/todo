package io.fluxzero.todo.project.query;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.tracking.handling.HandleQuery;
import io.fluxzero.sdk.tracking.handling.Request;
import io.fluxzero.todo.authentication.Sender;
import io.fluxzero.todo.project.model.Task;

import java.util.List;

public record FindMyTasks() implements Request<List<Task>> {

    @HandleQuery
    List<Task> find(Sender sender) {
        return Fluxzero.search(Task.class)
                .match(sender.userId(), "assignee")
                .fetch(100);
    }
}