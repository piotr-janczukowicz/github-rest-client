package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubMilestone(
        String url,
        String htmlUrl,
        String labelsUrl,
        long id,
        String nodeId,
        int number,
        GitHubMilestoneState state,
        String title,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String description,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser creator,
        int openIssues,
        int closedIssues,
        Instant createdAt,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant closedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant dueOn) {
    public GitHubMilestone {
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(labelsUrl, "labelsUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
    }
}
