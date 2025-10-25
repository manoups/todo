package io.fluxzero.todo.project;

import io.fluxzero.sdk.Fluxzero;
import io.fluxzero.sdk.tracking.handling.HandleEvent;
import io.fluxzero.todo.project.command.AddTask;
import io.fluxzero.todo.project.command.CancelTask;
import io.fluxzero.todo.project.command.CompleteTask;
import io.fluxzero.todo.project.command.TaskUpdate;
import io.fluxzero.todo.project.notifications.TaskExpiry;
import org.springframework.stereotype.Component;

@Component
public class TaskScheduler {

    @HandleEvent
    void handle(AddTask event) {
        if (event.details().deadline() != null) {
            Fluxzero.schedule(new TaskExpiry(event.taskId()),
                    event.details().deadline());
        }
    }

    @HandleEvent(allowedClasses = {CompleteTask.class, CancelTask.class})
    void handle(TaskUpdate event) {
        Fluxzero.cancelSchedule(new TaskExpiry(event.taskId()));
    }
}