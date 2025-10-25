package io.fluxzero.todo.project;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.web.*;
import io.fluxzero.todo.project.command.CreateProject;
import io.fluxzero.todo.project.command.UpdateProject;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.ProjectDetails;
import io.fluxzero.todo.project.model.ProjectId;
import io.fluxzero.todo.project.model.Task;
import io.fluxzero.todo.project.query.FindMyTasks;
import io.fluxzero.todo.project.query.GetMyProjects;
import io.fluxzero.todo.project.query.GetProject;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Path("projects")
public class ProjectEndpoint {

    @HandlePost
    ProjectId handle(ProjectDetails details) {
        ProjectId id = Fluxzero.generateId(ProjectId.class);
        Fluxzero.sendCommandAndWait(new CreateProject(id, details));
        return id;
    }

    @HandleGet
    List<Project> getProjects() {
        return Fluxzero.queryAndWait(new GetMyProjects());
    }

    @HandleGet("{projectId}")
    Project getProject(@PathParam ProjectId projectId) {
        return Fluxzero.queryAndWait(new GetProject(projectId));
    }

    @HandlePut("{projectId}")
    void updateProject(@PathParam ProjectId projectId, ProjectDetails details) {
        Fluxzero.sendCommandAndWait(new UpdateProject(projectId, details));
    }

    @HandleGet("tasks")
    List<Task> getMyTasks() {
        return Fluxzero.queryAndWait(new FindMyTasks());
    }
}
