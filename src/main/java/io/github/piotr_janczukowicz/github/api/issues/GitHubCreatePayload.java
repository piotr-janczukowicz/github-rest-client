package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreatePayload(
        GitHubCreateIssueTitle title,
        @Nullable String body,
        @Nullable String status,
        @Nullable OptionalNull<GitHubIssueMilestoneReference> milestone,
        @Nullable List<GitHubCreateIssueLabel> labels,
        @Nullable List<String> assignees,
        @Nullable List<GitHubCreateIssueFieldValue> issueFieldValues,
        @Nullable OptionalNull<String> type,
        @Nullable Long parentIssueId) {
    public GitHubCreatePayload {
        requireNonNull(title, "title");
        labels = ListUtils.copy(labels);
        assignees = ListUtils.copy(assignees);
        issueFieldValues = ListUtils.copy(issueFieldValues);
    }
}
