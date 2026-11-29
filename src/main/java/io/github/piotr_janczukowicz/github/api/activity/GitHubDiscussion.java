package io.github.piotr_janczukowicz.github.api.activity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubLabel;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubDiscussion(
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String activeLockReason,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant answerChosenAt,

        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubDiscussionUser answerChosenBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable String answerHtmlUrl,
        @Nullable GitHubDiscussionAuthorAssociation authorAssociation,
        String body,
        GitHubDiscussionCategory category,
        int comments,
        Instant createdAt,
        String htmlUrl,
        long id,
        boolean locked,
        String nodeId,
        int number,
        @Nullable GitHubDiscussionReactions reactions,
        String repositoryUrl,
        GitHubDiscussionState state,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubDiscussionStateReason stateReason,
        @Nullable String timelineUrl,
        String title,
        Instant updatedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubDiscussionUser user,
        @Nullable List<GitHubLabel> labels) {
    public GitHubDiscussion {
        requireNonNull(body, "body");
        requireNonNull(category, "category");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(nodeId, "nodeId");
        requireNonNull(repositoryUrl, "repositoryUrl");
        requireNonNull(state, "state");
        requireNonNull(title, "title");
        requireNonNull(updatedAt, "updatedAt");
    }
}
