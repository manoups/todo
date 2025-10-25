package io.fluxzero.todo.project.notifications;

import io.fluxzero.sdk.test.TestFixture;
import io.fluxzero.todo.project.ProjectCommandHandler;
import io.fluxzero.todo.project.TaskScheduler;
import org.junit.jupiter.api.Test;

import java.time.Duration;

class SlackNotifierTest {
    String slackWebhookUrl = "http://slack.test";

    TestFixture fixture = TestFixture.create(
            new ProjectCommandHandler(),
            new TaskScheduler(),
            new SlackNotifier()
    ).withProperty("slack.webhook.url", slackWebhookUrl);

    @Test
    void notifyAssigneeWhenDeadlineIsMissed() {
        fixture
                .givenCommands(
                        "/project/create-project.json",
                        "/project/add-task-30day-timeout.json"
                )
                .whenTimeElapses(Duration.ofDays(30))
                .expectWebRequests("/project/slack-notification.json");
    }

    @Test
    void doNotNotifyIfTaskWasCompletedBeforeDeadline() {
        fixture
                .givenCommands(
                        "/project/create-project.json",
                        "/project/add-task-30day-timeout.json",
                        "/project/complete-task.json"
                )
                .whenTimeElapses(Duration.ofDays(30))
                .expectNoWebRequests();
    }
}