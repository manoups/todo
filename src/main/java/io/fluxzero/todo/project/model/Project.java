package io.fluxzero.todo.project.model;

import io.fluxzero.sdk.modeling.Aggregate;
import io.fluxzero.sdk.modeling.EntityId;
import io.fluxzero.sdk.modeling.Member;
import io.fluxzero.todo.user.api.UserId;
import lombok.With;

import java.util.List;

@Aggregate(searchable = true)
public record Project(@EntityId ProjectId id,
                      @With ProjectDetails details,
                      UserId ownerId,
                      @Member @With List<Task> tasks) {
}
