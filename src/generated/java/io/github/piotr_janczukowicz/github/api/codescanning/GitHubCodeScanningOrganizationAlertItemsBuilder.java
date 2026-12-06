package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCodeScanningOrganizationAlertItemsBuilder {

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
    private GitHubSimpleRepository repository;
    private GitHubSimpleUser dismissalApprovedBy;
    private List<GitHubSimpleUser> assignees;

    private GitHubCodeScanningOrganizationAlertItemsBuilder() {}

    public static GitHubCodeScanningOrganizationAlertItemsBuilder builder() {
        return new GitHubCodeScanningOrganizationAlertItemsBuilder();
    }

    public static GitHubCodeScanningOrganizationAlertItemsBuilder builder(final GitHubCodeScanningOrganizationAlertItems from) {
        return new GitHubCodeScanningOrganizationAlertItemsBuilder()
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
                .repository(from.repository())
                .dismissalApprovedBy(from.dismissalApprovedBy())
                .assignees(from.assignees());
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder instancesUrl(final String instancesUrl) {
        this.instancesUrl = instancesUrl;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder state(final GitHubCodeScanningAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder fixedAt(final Instant fixedAt) {
        this.fixedAt = fixedAt;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder dismissedBy(final GitHubSimpleUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder dismissedReason(final GitHubCodeScanningAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder rule(final GitHubCodeScanningAlertRuleSummary rule) {
        this.rule = rule;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder tool(final GitHubCodeScanningAnalysisTool tool) {
        this.tool = tool;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder mostRecentInstance(final GitHubCodeScanningAlertInstance mostRecentInstance) {
        this.mostRecentInstance = mostRecentInstance;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder dismissalApprovedBy(final GitHubSimpleUser dismissalApprovedBy) {
        this.dismissalApprovedBy = dismissalApprovedBy;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItemsBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubCodeScanningOrganizationAlertItems build() {
        return new GitHubCodeScanningOrganizationAlertItems(number, createdAt, updatedAt, url, htmlUrl, instancesUrl, state, fixedAt, dismissedBy, dismissedAt, dismissedReason, dismissedComment, rule, tool, mostRecentInstance, repository, dismissalApprovedBy, assignees);
    }
}
