package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubJobBuilder {

    private long id;
    private long runId;
    private String runUrl;
    private Integer runAttempt;
    private String nodeId;
    private String headSha;
    private String url;
    private String htmlUrl;
    private GitHubJobStatus status;
    private GitHubJobConclusion conclusion;
    private Instant createdAt;
    private Instant startedAt;
    private Instant completedAt;
    private String name;
    private List<GitHubJobStep> steps;
    private String checkRunUrl;
    private List<String> labels;
    private Long runnerId;
    private String runnerName;
    private Long runnerGroupId;
    private String runnerGroupName;
    private String workflowName;
    private String headBranch;

    private GitHubJobBuilder() {}

    public static GitHubJobBuilder builder() {
        return new GitHubJobBuilder();
    }

    public static GitHubJobBuilder builder(final GitHubJob from) {
        return new GitHubJobBuilder()
                .id(from.id())
                .runId(from.runId())
                .runUrl(from.runUrl())
                .runAttempt(from.runAttempt())
                .nodeId(from.nodeId())
                .headSha(from.headSha())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .status(from.status())
                .conclusion(from.conclusion())
                .createdAt(from.createdAt())
                .startedAt(from.startedAt())
                .completedAt(from.completedAt())
                .name(from.name())
                .steps(from.steps())
                .checkRunUrl(from.checkRunUrl())
                .labels(from.labels())
                .runnerId(from.runnerId())
                .runnerName(from.runnerName())
                .runnerGroupId(from.runnerGroupId())
                .runnerGroupName(from.runnerGroupName())
                .workflowName(from.workflowName())
                .headBranch(from.headBranch());
    }

    public GitHubJobBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubJobBuilder runId(final long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubJobBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubJobBuilder runAttempt(final Integer runAttempt) {
        this.runAttempt = runAttempt;
        return this;
    }

    public GitHubJobBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubJobBuilder headSha(final String headSha) {
        this.headSha = headSha;
        return this;
    }

    public GitHubJobBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubJobBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubJobBuilder status(final GitHubJobStatus status) {
        this.status = status;
        return this;
    }

    public GitHubJobBuilder conclusion(final GitHubJobConclusion conclusion) {
        this.conclusion = conclusion;
        return this;
    }

    public GitHubJobBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubJobBuilder startedAt(final Instant startedAt) {
        this.startedAt = startedAt;
        return this;
    }

    public GitHubJobBuilder completedAt(final Instant completedAt) {
        this.completedAt = completedAt;
        return this;
    }

    public GitHubJobBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubJobBuilder steps(final List<GitHubJobStep> steps) {
        this.steps = steps;
        return this;
    }

    public GitHubJobBuilder checkRunUrl(final String checkRunUrl) {
        this.checkRunUrl = checkRunUrl;
        return this;
    }

    public GitHubJobBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitHubJobBuilder runnerId(final Long runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitHubJobBuilder runnerName(final String runnerName) {
        this.runnerName = runnerName;
        return this;
    }

    public GitHubJobBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubJobBuilder runnerGroupName(final String runnerGroupName) {
        this.runnerGroupName = runnerGroupName;
        return this;
    }

    public GitHubJobBuilder workflowName(final String workflowName) {
        this.workflowName = workflowName;
        return this;
    }

    public GitHubJobBuilder headBranch(final String headBranch) {
        this.headBranch = headBranch;
        return this;
    }

    public GitHubJob build() {
        return new GitHubJob(id, runId, runUrl, runAttempt, nodeId, headSha, url, htmlUrl, status, conclusion, createdAt, startedAt, completedAt, name, steps, checkRunUrl, labels, runnerId, runnerName, runnerGroupId, runnerGroupName, workflowName, headBranch);
    }
}
