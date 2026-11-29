package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCodeScanningAlert(
        int number,
        Instant createdAt,
        @Nullable Instant updatedAt,
        String url,
        String htmlUrl,
        String instancesUrl,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCodeScanningAlertState state,
        @Nullable Instant fixedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser dismissedBy,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable Instant dismissedAt,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubCodeScanningAlertDismissedReason dismissedReason,
        @Nullable String dismissedComment,
        GitHubCodeScanningAlertRule rule,
        GitHubCodeScanningAnalysisTool tool,
        GitHubCodeScanningAlertInstance mostRecentInstance,
        @Nullable GitHubSimpleUser dismissalApprovedBy,
        @Nullable List<GitHubSimpleUser> assignees,
        @Nullable List<GitHubPullRequestSimple> linkedPullRequests,
        @Nullable List<GitHubCodeScanningAlertLinkedIssue> linkedIssues) {
    public GitHubCodeScanningAlert {
        requireNonNull(createdAt, "createdAt");
        requireNonNull(url, "url");
        requireNonNull(htmlUrl, "htmlUrl");
        requireNonNull(instancesUrl, "instancesUrl");
        requireMaxLength(dismissedComment, 280, "dismissedComment");
        requireNonNull(rule, "rule");
        requireNonNull(tool, "tool");
        requireNonNull(mostRecentInstance, "mostRecentInstance");
    }
}
