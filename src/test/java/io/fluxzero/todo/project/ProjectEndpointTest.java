package io.fluxzero.todo.project;

import io.fluxzero.sdk.test.TestFixture;
import io.fluxzero.todo.project.command.CreateProject;
import io.fluxzero.todo.project.command.UpdateProject;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.ProjectId;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;

class ProjectEndpointTest {

    TestFixture fixture = TestFixture.create(new ProjectCommandHandler(),
            new ProjectEndpoint());

    @Test
    void createProjectViaPost() {
        fixture.whenPost("/projects", "/project/create-project-request.json")
                .expectResult(ProjectId.class)
                .expectEvents(CreateProject.class);
    }

    @Test
    void renameProjectViaHttp() {
        fixture.givenCommands("/project/create-project.json")
                .whenPut("/projects/p1", "/project/rename-project-request.json")
                .expectEvents("/project/rename-project.json");
    }

    @Test
    void updateProject() {
        fixture.whenPost("/projects", "/project/create-project-request.json")
                .andThen()
                .whenPut("/projects/{projectId}", "/project/rename-project-request.json")
                .expectEvents(UpdateProject.class);
    }

    @Test
    void listProjectsViaGet() {
        fixture.givenCommands("/project/create-project.json")
                .whenGet("/projects")
                .<List<Project>>expectResult(hasSize(1));
    }

    @Test
    void renamingNonExistentProjectFails() {
        fixture.whenPut("/projects/p1", "/project/rename-project-request.json")
                .expectExceptionalResult(ProjectErrors.notFound);
    }
}