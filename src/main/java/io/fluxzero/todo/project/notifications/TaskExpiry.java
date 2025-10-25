package io.fluxzero.todo.project.notifications;

import io.fluxzero.todo.project.model.TaskId;
import jakarta.validation.constraints.NotNull;

public record TaskExpiry(TaskId taskId) {
}
