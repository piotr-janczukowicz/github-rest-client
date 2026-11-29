package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateAlertPayload(
        @Nullable GitHubCodeScanningAlertSetState state,
        @Nullable OptionalNull<GitHubCodeScanningAlertDismissedReason> dismissedReason,
        @Nullable OptionalNull<String> dismissedComment,
        @Nullable Boolean createRequest,
        @Nullable List<String> assignees) {
    public GitHubUpdateAlertPayload {
        if (dismissedComment != null) {
            requireMaxLength(dismissedComment.value(), 280, "dismissedComment");
        }
        assignees = ListUtils.copy(assignees);
        if (state == null && assignees == null) {
            throw new IllegalArgumentException("at least one of state or assignees is required");
        }
    }
}
