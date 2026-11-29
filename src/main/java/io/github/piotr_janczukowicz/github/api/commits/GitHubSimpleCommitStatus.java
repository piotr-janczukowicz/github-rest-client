package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSimpleCommitStatus(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        long id,
        String nodeId,
        String state,
        String context,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String targetUrl,
        @Nullable Boolean required,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String avatarUrl,
        String url,
        Instant createdAt,
        Instant updatedAt) {
    public GitHubSimpleCommitStatus {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(state, "state");
        requireNonNull(context, "context");
        requireNonNull(url, "url");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
