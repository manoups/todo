package io.fluxzero.todo.project.model;

import io.fluxzero.sdk.modeling.EntityId;
import io.fluxzero.todo.user.api.UserId;
import lombok.With;

public record Task(@EntityId TaskId taskId,
                   @With TaskDetails details,
                   @With UserId assignee,
                   @With boolean completed) {
}
