package io.fluxzero.todo.project.query;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.tracking.handling.HandleQuery;
import io.fluxzero.sdk.tracking.handling.Request;
import io.fluxzero.todo.authentication.Sender;
import io.fluxzero.todo.project.model.Project;

import java.util.List;

public record SearchProjects(String term) implements Request<List<Project>> {

    @HandleQuery
    List<Project> search(Sender sender) {
        return Fluxzero.search(Project.class)
                .lookAhead(term)
                .match(sender.isAdmin() ? null : sender.userId(), "ownerId")
                .fetch(100);
    }
}