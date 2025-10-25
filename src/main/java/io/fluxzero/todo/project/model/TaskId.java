package io.fluxzero.todo.project.model;

import io.fluxzero.sdk.modeling.Id;

public final class TaskId extends Id<Task> {
    public TaskId(String id) {
        super(id);
    }
}
