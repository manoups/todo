package io.fluxzero.todo.project;

import io.fluxzero.sdk.test.TestFixture;
import io.fluxzero.todo.project.model.Task;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;

class TaskIndexerTest {
    TestFixture fixture = TestFixture.create(
            new ProjectCommandHandler(),
            new ProjectEndpoint(),
            new TaskIndexer()
    );

    @Test
    void queryTaskAfterAdding() {
        fixture.givenCommands("/project/create-project.json",
                        "/project/add-task.json")
                .whenGet("/projects/tasks")
                .expectResult(hasSize(1));
    }

    @Test
    void queryTaskAfterCanceling() {
        fixture.givenCommands("/project/create-project.json",
                        "/project/add-task.json",
                        "/project/cancel-task.json")
                .whenGet("/projects/tasks")
                .<List<Task>>expectResult(List::isEmpty);
    }
}