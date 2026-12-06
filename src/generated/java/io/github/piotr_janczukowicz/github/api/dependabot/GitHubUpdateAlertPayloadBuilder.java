package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateAlertPayloadBuilder {

    private GitHubDependabotAlertUpdateState state;
    private GitHubDependabotAlertDismissedReason dismissedReason;
    private String dismissedComment;
    private List<String> assignees;
    private GitHubDependabotAlertAgentAssignment agentAssignment;

    private GitHubUpdateAlertPayloadBuilder() {}

    public static GitHubUpdateAlertPayloadBuilder builder() {
        return new GitHubUpdateAlertPayloadBuilder();
    }

    public static GitHubUpdateAlertPayloadBuilder builder(final GitHubUpdateAlertPayload from) {
        return new GitHubUpdateAlertPayloadBuilder()
                .state(from.state())
                .dismissedReason(from.dismissedReason())
                .dismissedComment(from.dismissedComment())
                .assignees(from.assignees())
                .agentAssignment(from.agentAssignment());
    }

    public GitHubUpdateAlertPayloadBuilder state(final GitHubDependabotAlertUpdateState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder dismissedReason(final GitHubDependabotAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubUpdateAlertPayloadBuilder agentAssignment(final GitHubDependabotAlertAgentAssignment agentAssignment) {
        this.agentAssignment = agentAssignment;
        return this;
    }

    public GitHubUpdateAlertPayload build() {
        return new GitHubUpdateAlertPayload(state, dismissedReason, dismissedComment, assignees, agentAssignment);
    }
}
