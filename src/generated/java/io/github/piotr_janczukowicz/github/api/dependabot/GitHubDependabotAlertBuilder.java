package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubDependabotAlertBuilder {

    private int number;
    private GitHubDependabotAlertState state;
    private GitHubDependabotAlertDependency dependency;
    private GitHubDependabotAlertSecurityAdvisory securityAdvisory;
    private GitHubDependabotAlertSecurityVulnerability securityVulnerability;
    private String url;
    private String htmlUrl;
    private Instant createdAt;
    private Instant updatedAt;
    private Instant dismissedAt;
    private GitHubSimpleUser dismissedBy;
    private GitHubDependabotAlertDismissedReason dismissedReason;
    private String dismissedComment;
    private Instant fixedAt;
    private Instant autoDismissedAt;
    private GitHubDependabotAlertDismissalRequest dismissalRequest;
    private List<GitHubSimpleUser> assignees;
    private GitHubDependabotAlertReachability reachability;

    private GitHubDependabotAlertBuilder() {}

    public static GitHubDependabotAlertBuilder builder() {
        return new GitHubDependabotAlertBuilder();
    }

    public static GitHubDependabotAlertBuilder builder(final GitHubDependabotAlert from) {
        return new GitHubDependabotAlertBuilder()
                .number(from.number())
                .state(from.state())
                .dependency(from.dependency())
                .securityAdvisory(from.securityAdvisory())
                .securityVulnerability(from.securityVulnerability())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .dismissedAt(from.dismissedAt())
                .dismissedBy(from.dismissedBy())
                .dismissedReason(from.dismissedReason())
                .dismissedComment(from.dismissedComment())
                .fixedAt(from.fixedAt())
                .autoDismissedAt(from.autoDismissedAt())
                .dismissalRequest(from.dismissalRequest())
                .assignees(from.assignees())
                .reachability(from.reachability());
    }

    public GitHubDependabotAlertBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubDependabotAlertBuilder state(final GitHubDependabotAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubDependabotAlertBuilder dependency(final GitHubDependabotAlertDependency dependency) {
        this.dependency = dependency;
        return this;
    }

    public GitHubDependabotAlertBuilder securityAdvisory(final GitHubDependabotAlertSecurityAdvisory securityAdvisory) {
        this.securityAdvisory = securityAdvisory;
        return this;
    }

    public GitHubDependabotAlertBuilder securityVulnerability(final GitHubDependabotAlertSecurityVulnerability securityVulnerability) {
        this.securityVulnerability = securityVulnerability;
        return this;
    }

    public GitHubDependabotAlertBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDependabotAlertBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubDependabotAlertBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDependabotAlertBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDependabotAlertBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubDependabotAlertBuilder dismissedBy(final GitHubSimpleUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubDependabotAlertBuilder dismissedReason(final GitHubDependabotAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubDependabotAlertBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubDependabotAlertBuilder fixedAt(final Instant fixedAt) {
        this.fixedAt = fixedAt;
        return this;
    }

    public GitHubDependabotAlertBuilder autoDismissedAt(final Instant autoDismissedAt) {
        this.autoDismissedAt = autoDismissedAt;
        return this;
    }

    public GitHubDependabotAlertBuilder dismissalRequest(final GitHubDependabotAlertDismissalRequest dismissalRequest) {
        this.dismissalRequest = dismissalRequest;
        return this;
    }

    public GitHubDependabotAlertBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubDependabotAlertBuilder reachability(final GitHubDependabotAlertReachability reachability) {
        this.reachability = reachability;
        return this;
    }

    public GitHubDependabotAlert build() {
        return new GitHubDependabotAlert(number, state, dependency, securityAdvisory, securityVulnerability, url, htmlUrl, createdAt, updatedAt, dismissedAt, dismissedBy, dismissedReason, dismissedComment, fixedAt, autoDismissedAt, dismissalRequest, assignees, reachability);
    }
}
