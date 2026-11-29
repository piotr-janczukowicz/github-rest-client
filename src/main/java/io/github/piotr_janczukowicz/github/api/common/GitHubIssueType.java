package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueType(
        long id,
        String nodeId,
        String name,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @Nullable GitHubIssueTypeColor color,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Boolean isEnabled) {
    public GitHubIssueType {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
    }
}
