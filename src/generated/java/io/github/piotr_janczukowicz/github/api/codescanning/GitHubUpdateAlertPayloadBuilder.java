package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateAlertPayloadBuilder {

    private GitHubCodeScanningAlertSetState state;
    private OptionalNull<GitHubCodeScanningAlertDismissedReason> dismissedReason;
    private OptionalNull<String> dismissedComment;
    private Boolean createRequest;
    private List<String> assignees;

    private GitHubUpdateAlertPayloadBuilder() {}

    public static GitHubUpdateAlertPayloadBuilder builder() {
        return new GitHubUpdateAlertPayloadBuilder();
    }

    public static GitHubUpdateAlertPayloadBuilder builder(final GitHubUpdateAlertPayload from) {
        return new GitHubUpdateAlertPayloadBuilder()
                .state(from.state())
                .dismissedReason(from.dismissedReason())
                .dismissedComment(from.dismissedComment())
                .createRequest(from.createRequest())
                .assignees(from.assignees());
    }

    public GitHubUpdateAlertPayloadBuilder state(final GitHubCodeScanningAlertSetState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder dismissedReason(final OptionalNull<GitHubCodeScanningAlertDismissedReason> dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder dismissedComment(final OptionalNull<String> dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder createRequest(final Boolean createRequest) {
        this.createRequest = createRequest;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubUpdateAlertPayload build() {
        return new GitHubUpdateAlertPayload(state, dismissedReason, dismissedComment, createRequest, assignees);
    }
}
