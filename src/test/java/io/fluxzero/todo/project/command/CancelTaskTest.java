package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.test.TestFixture;
import io.fluxzero.todo.project.ProjectCommandHandler;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.ProjectId;
import io.fluxzero.todo.project.query.GetProject;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;

class CancelTaskTest {
    TestFixture fixture = TestFixture.create(new ProjectCommandHandler());

    @Test
    void addTask() {
        fixture.givenCommands("/project/create-project.json")
                .whenCommand("/project/add-task.json")
                .expectEvents("/project/add-task.json");
    }

    @Test
    void addAndRemoveTask() {
        fixture.givenCommands("/project/create-project.json", "/project/add-task.json")
                .whenQuery(new GetProject(new ProjectId("p1")))
                .mapResult(Project::tasks)
                .expectResult(hasSize(1))
                .andThen()
                .givenCommands("/project/cancel-task.json")
                .whenQuery(new GetProject(new ProjectId("p1")))
                .mapResult(Project::tasks)
                .expectResult(List::isEmpty);
    }
}