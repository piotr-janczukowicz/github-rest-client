package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubIssueComment(
        long id,
        String nodeId,
        String url,
        @Nullable String body,
        @Nullable String bodyText,
        @Nullable String bodyHtml,
        String htmlUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        Instant createdAt,
        Instant updatedAt,
        String issueUrl,
        @Nullable GitHubAuthorAssociation authorAssociation,
        @Nullable GitHubIntegration performedViaGithubApp,
        @Nullable GitHubReactionRollup reactions,
        @Nullable GitHubIssueCommentPinnedComment pin,
        @Nullable GitHubIssueCommentMinimized minimized) {
    public GitHubIssueComment {
        requireNonNull(nodeId, "nodeId");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(createdAt, "createdAt");
        requireNonNull(updatedAt, "updatedAt");
        requireNonNull(issueUrl, "issueUrl");
    }
}
