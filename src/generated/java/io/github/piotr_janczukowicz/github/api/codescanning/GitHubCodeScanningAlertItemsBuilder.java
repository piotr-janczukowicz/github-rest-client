package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeScanningAlertItemsBuilder {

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
    private GitHubCodeScanningAlertRuleSummary rule;
    private GitHubCodeScanningAnalysisTool tool;
    private GitHubCodeScanningAlertInstance mostRecentInstance;
    private GitHubSimpleUser dismissalApprovedBy;
    private List<GitHubSimpleUser> assignees;
    private List<GitHubPullRequestsOnAlerts> linkedPullRequests;
    private List<GitHubCodeScanningAlertLinkedIssue> linkedIssues;

    private GitHubCodeScanningAlertItemsBuilder() {}

    public static GitHubCodeScanningAlertItemsBuilder builder() {
        return new GitHubCodeScanningAlertItemsBuilder();
    }

    public static GitHubCodeScanningAlertItemsBuilder builder(final GitHubCodeScanningAlertItems from) {
        return new GitHubCodeScanningAlertItemsBuilder()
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

    public GitHubCodeScanningAlertItemsBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder instancesUrl(final String instancesUrl) {
        this.instancesUrl = instancesUrl;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder state(final GitHubCodeScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder fixedAt(final Instant fixedAt) {
        this.fixedAt = fixedAt;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder dismissedBy(final GitHubSimpleUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder dismissedReason(final GitHubCodeScanningAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder rule(final GitHubCodeScanningAlertRuleSummary rule) {
        this.rule = rule;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder tool(final GitHubCodeScanningAnalysisTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder mostRecentInstance(final GitHubCodeScanningAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder dismissalApprovedBy(final GitHubSimpleUser dismissalApprovedBy) {
        this.dismissalApprovedBy = dismissalApprovedBy;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder linkedPullRequests(final List<GitHubPullRequestsOnAlerts> linkedPullRequests) {
        this.linkedPullRequests = linkedPullRequests;
        return this;
    }

    public GitHubCodeScanningAlertItemsBuilder linkedIssues(final List<GitHubCodeScanningAlertLinkedIssue> linkedIssues) {
        this.linkedIssues = linkedIssues;
        return this;
    }

    public GitHubCodeScanningAlertItems build() {
        return new GitHubCodeScanningAlertItems(number, createdAt, updatedAt, url, htmlUrl, instancesUrl, state, fixedAt, dismissedBy, dismissedAt, dismissedReason, dismissedComment, rule, tool, mostRecentInstance, dismissalApprovedBy, assignees, linkedPullRequests, linkedIssues);
    }
}
