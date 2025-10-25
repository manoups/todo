package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.test.TestFixture;
import io.fluxzero.todo.project.ProjectCommandHandler;
import io.fluxzero.todo.project.ProjectErrors;
import io.fluxzero.todo.project.model.ProjectDetails;
import io.fluxzero.todo.project.model.ProjectId;
import org.junit.jupiter.api.Test;

class CreateProjectTest {
    TestFixture fixture = TestFixture.create(new ProjectCommandHandler());

    @Test
    void creatingProjectSucceeds() {
        var projectId = new ProjectId("p1");
        var details = new ProjectDetails("My first project", "Tutorial starter");
        var createProject = new CreateProject(projectId, details);

        fixture.whenCommand(createProject)
                .expectEvents(createProject);
    }

    @Test
    void creatingProjectSucceedsFromJson() {
        fixture.whenCommand("/project/create-project.json")
                .expectEvents("/project/create-project.json");
    }

    @Test
    void creatingProjectTwiceFails() {
        fixture.givenCommands("/project/create-project.json")
                .whenCommand("/project/create-project.json")
                .expectExceptionalResult(ProjectErrors.alreadyExists);
    }
}