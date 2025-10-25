package io.fluxzero.todo.project;

import io.fluxzero.sdk.test.TestFixture;
import io.fluxzero.todo.project.model.Project;
import io.fluxzero.todo.project.model.ProjectId;
import io.fluxzero.todo.project.query.GetMyProjects;
import io.fluxzero.todo.project.query.GetProject;
import io.fluxzero.todo.project.query.SearchProjects;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.hamcrest.Matchers.hasSize;

class ProjectQueryTest {
    TestFixture fixture = TestFixture.create(new ProjectCommandHandler());

    @Test
    void gettingProjectSucceeds() {
        fixture.givenCommands("/project/create-project.json")
                .whenQuery(new GetProject(new ProjectId("p1")))
                .expectResult(Project.class);
    }

    @Test
    void otherUserCannotGetProject() {
        fixture.givenCommands("/project/create-project.json")
                .whenQueryByUser("someRandomUser", new GetProject(new ProjectId("p1")))
                .expectNoResult();
    }

    @Test
    void getMyProjects() {
        fixture.givenCommands("/project/create-project.json")
                .whenQuery(new GetMyProjects())
                .expectResult(hasSize(1));
    }

    @Test
    void searchProjects() {
        fixture.givenCommands("/project/create-project.json")
                .whenQuery(new SearchProjects("starter"))
                .expectResult(hasSize(1))
                .andThen()
                .whenQuery(new SearchProjects("starting"))
                .expectResult(List::isEmpty);
    }
}