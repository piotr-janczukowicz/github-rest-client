package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeScanningAlertBuilder {

    private int number;
    private Instant createdAt;
    private Instant updatedAt;
    private String url;
    private String htmlUrl;
    private String instancesUrl;
    private GitHubCodeScanningAlertState state;
    private Instant fixedAt;
    private GitHubSimpleUser dismissedBy;
    private Instant dismissedAt;
    private GitHubCodeScanningAlertDismissedReason dismissedReason;
    private String dismissedComment;
    private GitHubCodeScanningAlertRule rule;
    private GitHubCodeScanningAnalysisTool tool;
    private GitHubCodeScanningAlertInstance mostRecentInstance;
    private GitHubSimpleUser dismissalApprovedBy;
    private List<GitHubSimpleUser> assignees;
    private List<GitHubPullRequestSimple> linkedPullRequests;
    private List<GitHubCodeScanningAlertLinkedIssue> linkedIssues;

    private GitHubCodeScanningAlertBuilder() {}

    public static GitHubCodeScanningAlertBuilder builder() {
        return new GitHubCodeScanningAlertBuilder();
    }

    public static GitHubCodeScanningAlertBuilder builder(final GitHubCodeScanningAlert from) {
        return new GitHubCodeScanningAlertBuilder()
                .number(from.number())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .instancesUrl(from.instancesUrl())
                .state(from.state())
                .fixedAt(from.fixedAt())
                .dismissedBy(from.dismissedBy())
                .dismissedAt(from.dismissedAt())
                .dismissedReason(from.dismissedReason())
                .dismissedComment(from.dismissedComment())
                .rule(from.rule())
                .tool(from.tool())
                .mostRecentInstance(from.mostRecentInstance())
                .dismissalApprovedBy(from.dismissalApprovedBy())
                .assignees(from.assignees())
                .linkedPullRequests(from.linkedPullRequests())
                .linkedIssues(from.linkedIssues());
    }

    public GitHubCodeScanningAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubCodeScanningAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeScanningAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeScanningAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeScanningAlertBuilder instancesUrl(final String instancesUrl) {
        this.instancesUrl = instancesUrl;
        return this;
    }

    public GitHubCodeScanningAlertBuilder state(final GitHubCodeScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningAlertBuilder fixedAt(final Instant fixedAt) {
        this.fixedAt = fixedAt;
        return this;
    }

    public GitHubCodeScanningAlertBuilder dismissedBy(final GitHubSimpleUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubCodeScanningAlertBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubCodeScanningAlertBuilder dismissedReason(final GitHubCodeScanningAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubCodeScanningAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubCodeScanningAlertBuilder rule(final GitHubCodeScanningAlertRule rule) {
        this.rule = rule;
        return this;
    }

    public GitHubCodeScanningAlertBuilder tool(final GitHubCodeScanningAnalysisTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubCodeScanningAlertBuilder mostRecentInstance(final GitHubCodeScanningAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubCodeScanningAlertBuilder dismissalApprovedBy(final GitHubSimpleUser dismissalApprovedBy) {
        this.dismissalApprovedBy = dismissalApprovedBy;
        return this;
    }

    public GitHubCodeScanningAlertBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubCodeScanningAlertBuilder linkedPullRequests(final List<GitHubPullRequestSimple> linkedPullRequests) {
        this.linkedPullRequests = linkedPullRequests;
        return this;
    }

    public GitHubCodeScanningAlertBuilder linkedIssues(final List<GitHubCodeScanningAlertLinkedIssue> linkedIssues) {
        this.linkedIssues = linkedIssues;
        return this;
    }

    public GitHubCodeScanningAlert build() {
        return new GitHubCodeScanningAlert(number, createdAt, updatedAt, url, htmlUrl, instancesUrl, state, fixedAt, dismissedBy, dismissedAt, dismissedReason, dismissedComment, rule, tool, mostRecentInstance, dismissalApprovedBy, assignees, linkedPullRequests, linkedIssues);
    }
}
