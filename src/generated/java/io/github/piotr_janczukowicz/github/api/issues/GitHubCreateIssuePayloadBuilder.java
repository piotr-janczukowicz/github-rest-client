package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateIssuePayloadBuilder {

    private GitHubCreateIssueTitle title;
    private String body;
    private String status;
    private OptionalNull<GitHubIssueMilestoneReference> milestone;
    private List<GitHubCreateIssueLabel> labels;
    private List<String> assignees;
    private List<GitHubCreateIssueFieldValue> issueFieldValues;
    private OptionalNull<String> type;
    private Long parentIssueId;

    private GitHubCreateIssuePayloadBuilder() {}

    public static GitHubCreateIssuePayloadBuilder builder() {
        return new GitHubCreateIssuePayloadBuilder();
    }

    public static GitHubCreateIssuePayloadBuilder builder(final GitHubCreateIssuePayload from) {
        return new GitHubCreateIssuePayloadBuilder()
                .title(from.title())
                .body(from.body())
                .status(from.status())
                .milestone(from.milestone())
                .labels(from.labels())
                .assignees(from.assignees())
                .issueFieldValues(from.issueFieldValues())
                .type(from.type())
                .parentIssueId(from.parentIssueId());
    }

    public GitHubCreateIssuePayloadBuilder title(final GitHubCreateIssueTitle title) {
        this.title = title;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder body(final String body) {
        this.body = body;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder milestone(final OptionalNull<GitHubIssueMilestoneReference> milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder labels(final List<GitHubCreateIssueLabel> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder issueFieldValues(final List<GitHubCreateIssueFieldValue> issueFieldValues) {
        this.issueFieldValues = issueFieldValues;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder type(final OptionalNull<String> type) {
        this.type = type;
        return this;
    }

    public GitHubCreateIssuePayloadBuilder parentIssueId(final Long parentIssueId) {
        this.parentIssueId = parentIssueId;
        return this;
    }

    public GitHubCreateIssuePayload build() {
        return new GitHubCreateIssuePayload(title, body, status, milestone, labels, assignees, issueFieldValues, type, parentIssueId);
    }
}
