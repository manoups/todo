package io.fluxzero.todo.project.command;

import io.fluxzero.sdk.test.TestFixture;
import io.fluxzero.todo.project.ProjectCommandHandler;
import io.fluxzero.todo.project.ProjectErrors;
import org.junit.jupiter.api.Test;

class UpdateProjectTest {
    TestFixture fixture = TestFixture.create(new ProjectCommandHandler());

    @Test
    void renamingProjectSucceeds() {
        fixture.givenCommands("/project/create-project.json")
                .whenCommand("/project/rename-project.json")
                .expectEvents("/project/rename-project.json");
    }

    @Test
    void renamingNonExistentProjectFails() {
        fixture.whenCommand("/project/rename-project.json")
                .expectExceptionalResult(ProjectErrors.notFound);
    }
    @Test
    void renamingProjectByNonOwnerFails() {
        fixture.givenCommands("/project/create-project.json")
                .whenCommandByUser("somebodyElse", "/project/rename-project.json")
                .expectExceptionalResult(ProjectErrors.unauthorized);
    }
}