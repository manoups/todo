package io.fluxzero.todo.project.model;

import io.fluxzero.sdk.modeling.Id;

public class ProjectId extends Id<Project> {
    public ProjectId(String id) {
        super(id);
    }
}
