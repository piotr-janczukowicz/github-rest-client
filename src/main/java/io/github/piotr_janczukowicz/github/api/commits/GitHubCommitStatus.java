package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCommitStatus(
        String url,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String avatarUrl,
        long id,
        String nodeId,
        String state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String targetUrl,
        String context,

        Instant createdAt,

        Instant updatedAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser creator) {
    public GitHubCommitStatus {
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(state, "state");
        requireNonNull(context, "context");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
