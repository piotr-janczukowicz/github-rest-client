package io.github.piotr_janczukowicz.github.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUpdateIssuePayload(
        @Nullable OptionalNull<GitHubUpdateIssueTitle> title,
        @Nullable OptionalNull<String> body,
        @Nullable GitHubIssueState state,
        @Nullable String status,
        @Nullable OptionalNull<GitHubIssueStateReason> stateReason,
        @Nullable Long duplicateIssueId,
        @Nullable OptionalNull<GitHubIssueMilestoneReference> milestone,
        @Nullable List<GitHubUpdateIssueLabel> labels,
        @Nullable List<GitHubUpdateIssueAssignee> assignees,
        @Nullable List<GitHubUpdateIssueFieldValue> issueFieldValues,
        @Nullable OptionalNull<GitHubUpdateIssueType> type) {
    public GitHubUpdateIssuePayload {
        labels = ListUtils.copy(labels);
        assignees = ListUtils.copy(assignees);
        issueFieldValues = ListUtils.copy(issueFieldValues);
    }
}
