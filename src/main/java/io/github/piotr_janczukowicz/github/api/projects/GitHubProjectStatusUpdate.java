package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubProjectStatusUpdate(
        long id,
        String nodeId,
        @Nullable String projectNodeId,
        @Nullable GitHubSimpleUser creator,
        Instant createdAt,
        Instant updatedAt,
        @Nullable GitHubProjectStatus status,
        @Nullable LocalDate startDate,
        @Nullable LocalDate targetDate,
        @Nullable String body) {
    public GitHubProjectStatusUpdate {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
