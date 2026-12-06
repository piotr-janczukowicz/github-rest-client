package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueState;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueStateReason;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateIssuePayloadBuilder {

    private OptionalNull<GitHubUpdateIssueTitle> title;
    private OptionalNull<String> body;
    private GitHubIssueState state;
    private String status;
    private OptionalNull<GitHubIssueStateReason> stateReason;
    private Long duplicateIssueId;
    private OptionalNull<GitHubIssueMilestoneReference> milestone;
    private List<GitHubUpdateIssueLabel> labels;
    private List<GitHubUpdateIssueAssignee> assignees;
    private List<GitHubUpdateIssueFieldValue> issueFieldValues;
    private OptionalNull<GitHubUpdateIssueType> type;

    private GitHubUpdateIssuePayloadBuilder() {}

    public static GitHubUpdateIssuePayloadBuilder builder() {
        return new GitHubUpdateIssuePayloadBuilder();
    }

    public static GitHubUpdateIssuePayloadBuilder builder(final GitHubUpdateIssuePayload from) {
        return new GitHubUpdateIssuePayloadBuilder()
                .title(from.title())
                .body(from.body())
                .state(from.state())
                .status(from.status())
                .stateReason(from.stateReason())
                .duplicateIssueId(from.duplicateIssueId())
                .milestone(from.milestone())
                .labels(from.labels())
                .assignees(from.assignees())
                .issueFieldValues(from.issueFieldValues())
                .type(from.type());
    }

    public GitHubUpdateIssuePayloadBuilder title(final OptionalNull<GitHubUpdateIssueTitle> title) {
        this.title = title;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder body(final OptionalNull<String> body) {
        this.body = body;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder state(final GitHubIssueState state) {
        this.state = state;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder stateReason(final OptionalNull<GitHubIssueStateReason> stateReason) {
        this.stateReason = stateReason;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder duplicateIssueId(final Long duplicateIssueId) {
        this.duplicateIssueId = duplicateIssueId;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder milestone(final OptionalNull<GitHubIssueMilestoneReference> milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder labels(final List<GitHubUpdateIssueLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder assignees(final List<GitHubUpdateIssueAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder issueFieldValues(final List<GitHubUpdateIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubUpdateIssuePayloadBuilder type(final OptionalNull<GitHubUpdateIssueType> type) {
        this.type = type;
        return this;
    }

    public GitHubUpdateIssuePayload build() {
        return new GitHubUpdateIssuePayload(title, body, state, status, stateReason, duplicateIssueId, milestone, labels, assignees, issueFieldValues, type);
    }
}
