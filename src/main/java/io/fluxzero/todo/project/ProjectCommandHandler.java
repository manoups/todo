package io.fluxzero.todo.project;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.tracking.handling.HandleCommand;
import io.fluxzero.todo.project.command.ProjectCommand;
import org.springframework.stereotype.Component;

@Component
public class ProjectCommandHandler {

    @HandleCommand
    void handle(ProjectCommand command) {
        Fluxzero.loadEntity(command.projectId())
                .assertAndApply(command);
    }
}