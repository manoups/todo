package io.fluxzero.todo.project.notifications;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.configuration.ApplicationProperties;
import io.fluxzero.sdk.configuration.spring.ConditionalOnProperty;
import io.fluxzero.sdk.tracking.handling.HandleSchedule;
import io.fluxzero.sdk.web.WebRequest;
import io.fluxzero.todo.project.model.Task;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
@ConditionalOnProperty("slack.webhook.url")
public class SlackNotifier {

    @HandleSchedule
    void notifyAssignee(TaskExpiry expiry) {
        Task task = Fluxzero.loadEntity(expiry.taskId()).get();
        if (task != null) {
            var message = String.format("Task '%s' has expired!", task.details().name());
            var slackUrl = ApplicationProperties.getProperty("slack.webhook.url");
            Fluxzero.sendWebRequest(
                    WebRequest.post(slackUrl)
                            .payload(Map.of("text", message))
                            .build()
            );
        }
    }
}
