package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@RecordBuilder
public record GitHubCommitComment(
        String htmlUrl,
        String url,
        long id,
        String nodeId,
        String body,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String path,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer position,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Integer line,
        String commitId,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        Instant createdAt,
        Instant updatedAt,
        GitHubAuthorAssociation authorAssociation,
        @Nullable GitHubReactionRollup reactions)
        implements GitHubTimelineComment {
    public GitHubCommitComment {
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(url, "url");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(body, "body");
        requireNonNull(commitId, "commitId");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(authorAssociation, "authorAssociation");
    }
}
