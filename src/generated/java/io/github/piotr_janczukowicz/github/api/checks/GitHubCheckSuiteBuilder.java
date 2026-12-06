package io.github.piotr_janczukowicz.github.api.checks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteConclusion;
import io.github.piotr_janczukowicz.github.api.common.GitHubCheckSuiteStatus;
import io.github.piotr_janczukowicz.github.api.common.GitHubIntegration;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestMinimal;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleCommit;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubCheckSuiteBuilder {

    private long id;
    private String nodeId;
    private String headBranch;
    private String headSha;
    private GitHubCheckSuiteStatus status;
    private GitHubCheckSuiteConclusion conclusion;
    private String url;
    private String before;
    private String after;
    private List<GitHubPullRequestMinimal> pullRequests;
    private GitHubIntegration app;
    private GitHubMinimalRepository repository;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubSimpleCommit headCommit;
    private int latestCheckRunsCount;
    private String checkRunsUrl;
    private Boolean rerequestable;
    private Boolean runsRerequestable;

    private GitHubCheckSuiteBuilder() {}

    public static GitHubCheckSuiteBuilder builder() {
        return new GitHubCheckSuiteBuilder();
    }

    public static GitHubCheckSuiteBuilder builder(final GitHubCheckSuite from) {
        return new GitHubCheckSuiteBuilder()
                .id(from.id())
                .nodeId(from.nodeId())
                .headBranch(from.headBranch())
                .headSha(from.headSha())
                .status(from.status())
                .conclusion(from.conclusion())
                .url(from.url())
                .before(from.before())
                .after(from.after())
                .pullRequests(from.pullRequests())
                .app(from.app())
                .repository(from.repository())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .headCommit(from.headCommit())
                .latestCheckRunsCount(from.latestCheckRunsCount())
                .checkRunsUrl(from.checkRunsUrl())
                .rerequestable(from.rerequestable())
                .runsRerequestable(from.runsRerequestable());
    }

    public GitHubCheckSuiteBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCheckSuiteBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCheckSuiteBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubCheckSuiteBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubCheckSuiteBuilder status(final GitHubCheckSuiteStatus status) {
        this.status = status;
        return this;
    }

    public GitHubCheckSuiteBuilder conclusion(final GitHubCheckSuiteConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubCheckSuiteBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCheckSuiteBuilder before(final String before) {
        this.before = before;
        return this;
    }

    public GitHubCheckSuiteBuilder after(final String after) {
        this.after = after;
        return this;
    }

    public GitHubCheckSuiteBuilder pullRequests(final List<GitHubPullRequestMinimal> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubCheckSuiteBuilder app(final GitHubIntegration app) {
        this.app = app;
        return this;
    }

    public GitHubCheckSuiteBuilder repository(final GitHubMinimalRepository repository) {
        this.repository = repository;
        return this;
    }

    public GitHubCheckSuiteBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCheckSuiteBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCheckSuiteBuilder headCommit(final GitHubSimpleCommit headCommit) {
        this.headCommit = headCommit;
        return this;
    }

    public GitHubCheckSuiteBuilder latestCheckRunsCount(final int latestCheckRunsCount) {
        this.latestCheckRunsCount = latestCheckRunsCount;
        return this;
    }

    public GitHubCheckSuiteBuilder checkRunsUrl(final String checkRunsUrl) {
        this.checkRunsUrl = checkRunsUrl;
        return this;
    }

    public GitHubCheckSuiteBuilder rerequestable(final Boolean rerequestable) {
        this.rerequestable = rerequestable;
        return this;
    }

    public GitHubCheckSuiteBuilder runsRerequestable(final Boolean runsRerequestable) {
        this.runsRerequestable = runsRerequestable;
        return this;
    }

    public GitHubCheckSuite build() {
        return new GitHubCheckSuite(id, nodeId, headBranch, headSha, status, conclusion, url, before, after, pullRequests, app, repository, createdAt, updatedAt, headCommit, latestCheckRunsCount, checkRunsUrl, rerequestable, runsRerequestable);
    }
}
