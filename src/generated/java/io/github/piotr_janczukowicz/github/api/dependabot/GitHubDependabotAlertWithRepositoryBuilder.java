package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubDependabotAlertWithRepositoryBuilder {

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
    private GitHubDependabotAlertWithRepositoryReachability reachability;
    private GitHubSimpleRepository repository;

    private GitHubDependabotAlertWithRepositoryBuilder() {}

    public static GitHubDependabotAlertWithRepositoryBuilder builder() {
        return new GitHubDependabotAlertWithRepositoryBuilder();
    }

    public static GitHubDependabotAlertWithRepositoryBuilder builder(final GitHubDependabotAlertWithRepository from) {
        return new GitHubDependabotAlertWithRepositoryBuilder()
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
                .reachability(from.reachability())
                .repository(from.repository());
    }

    public GitHubDependabotAlertWithRepositoryBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder state(final GitHubDependabotAlertState state) {
        this.state = state;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder dependency(final GitHubDependabotAlertDependency dependency) {
        this.dependency = dependency;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder securityAdvisory(final GitHubDependabotAlertSecurityAdvisory securityAdvisory) {
        this.securityAdvisory = securityAdvisory;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder securityVulnerability(final GitHubDependabotAlertSecurityVulnerability securityVulnerability) {
        this.securityVulnerability = securityVulnerability;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder dismissedAt(final Instant dismissedAt) {
        this.dismissedAt = dismissedAt;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder dismissedBy(final GitHubSimpleUser dismissedBy) {
        this.dismissedBy = dismissedBy;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder dismissedReason(final GitHubDependabotAlertDismissedReason dismissedReason) {
        this.dismissedReason = dismissedReason;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder dismissedComment(final String dismissedComment) {
        this.dismissedComment = dismissedComment;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder fixedAt(final Instant fixedAt) {
        this.fixedAt = fixedAt;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder autoDismissedAt(final Instant autoDismissedAt) {
        this.autoDismissedAt = autoDismissedAt;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder dismissalRequest(final GitHubDependabotAlertDismissalRequest dismissalRequest) {
        this.dismissalRequest = dismissalRequest;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder assignees(final List<GitHubSimpleUser> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder reachability(final GitHubDependabotAlertWithRepositoryReachability reachability) {
        this.reachability = reachability;
        return this;
    }

    public GitHubDependabotAlertWithRepositoryBuilder repository(final GitHubSimpleRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubDependabotAlertWithRepository build() {
        return new GitHubDependabotAlertWithRepository(number, state, dependency, securityAdvisory, securityVulnerability, url, htmlUrl, createdAt, updatedAt, dismissedAt, dismissedBy, dismissedReason, dismissedComment, fixedAt, autoDismissedAt, dismissalRequest, assignees, reachability, repository);
    }
}
