package io.github.piotr_janczukowicz.github.api.dependabot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateAlertPayload(
        @Nullable GitHubDependabotAlertUpdateState state,
        @Nullable GitHubDependabotAlertDismissedReason dismissedReason,
        @Nullable String dismissedComment,
        @Nullable List<String> assignees,
        @Nullable GitHubDependabotAlertAgentAssignment agentAssignment) {
    public GitHubUpdateAlertPayload {
        requireMaxLength(dismissedComment, 280, "dismissedComment");
        assignees = ListUtils.copy(assignees);
        if (state == null && assignees == null) {
            throw new IllegalArgumentException("at least one of state or assignees is required");
        }
    }
}
