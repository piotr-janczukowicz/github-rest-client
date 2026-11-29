package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubWorkflow(
        long id,
        String nodeId,
        String name,
        String path,
        GitHubWorkflowState state,
        Instant createdAt,
        Instant updatedAt,
        String url,
        String htmlUrl,
        String badgeUrl,
        @Nullable Instant deletedAt) {
    public GitHubWorkflow {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(name, "name");
        requireNonNull(path, "path");
        requireNonNull(state, "state");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(badgeUrl, "badgeUrl");
    }
}
