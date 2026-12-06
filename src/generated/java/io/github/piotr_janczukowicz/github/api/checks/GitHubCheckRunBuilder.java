package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimal;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCheckRunBuilder {

    private long id;
    private String headSha;
    private String nodeId;
    private String externalId;
    private String url;
    private String htmlUrl;
    private String detailsUrl;
    private GitHubCheckRunStatus status;
    private GitHubCheckRunConclusion conclusion;
    private Instant startedAt;
    private Instant completedAt;
    private GitHubCheckRunOutput output;
    private String name;
    private GitHubCheckRunCheckSuite checkSuite;
    private GitHubIntegration app;
    private List<GitHubPullRequestMinimal> pullRequests;
    private GitHubDeploymentSimple deployment;

    private GitHubCheckRunBuilder() {}

    public static GitHubCheckRunBuilder builder() {
        return new GitHubCheckRunBuilder();
    }

    public static GitHubCheckRunBuilder builder(final GitHubCheckRun from) {
        return new GitHubCheckRunBuilder()
                .id(from.id())
                .headSha(from.headSha())
                .nodeId(from.nodeId())
                .externalId(from.externalId())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .detailsUrl(from.detailsUrl())
                .status(from.status())
                .conclusion(from.conclusion())
                .startedAt(from.startedAt())
                .completedAt(from.completedAt())
                .output(from.output())
                .name(from.name())
                .checkSuite(from.checkSuite())
                .app(from.app())
                .pullRequests(from.pullRequests())
                .deployment(from.deployment());
    }

    public GitHubCheckRunBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCheckRunBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubCheckRunBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCheckRunBuilder externalId(final String externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubCheckRunBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCheckRunBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubCheckRunBuilder detailsUrl(final String detailsUrl) {
        this.detailsUrl = detailsUrl;
        return this;
    }

    public GitHubCheckRunBuilder status(final GitHubCheckRunStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCheckRunBuilder conclusion(final GitHubCheckRunConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubCheckRunBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubCheckRunBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubCheckRunBuilder output(final GitHubCheckRunOutput output) {
        this.output = output;
        return this;
    }

    public GitHubCheckRunBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCheckRunBuilder checkSuite(final GitHubCheckRunCheckSuite checkSuite) {
        this.checkSuite = checkSuite;
        return this;
    }

    public GitHubCheckRunBuilder app(final GitHubIntegration app) {
        this.app = app;
        return this;
    }

    public GitHubCheckRunBuilder pullRequests(final List<GitHubPullRequestMinimal> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubCheckRunBuilder deployment(final GitHubDeploymentSimple deployment) {
        this.deployment = deployment;
        return this;
    }

    public GitHubCheckRun build() {
        return new GitHubCheckRun(id, headSha, nodeId, externalId, url, htmlUrl, detailsUrl, status, conclusion, startedAt, completedAt, output, name, checkSuite, app, pullRequests, deployment);
    }
}
