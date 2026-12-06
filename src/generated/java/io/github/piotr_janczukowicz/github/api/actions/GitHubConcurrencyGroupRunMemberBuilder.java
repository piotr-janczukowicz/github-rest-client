package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubConcurrencyGroupRunMemberBuilder {

    private long runId;
    private String runName;
    private String runUrl;
    private String runHtmlUrl;
    private int position;
    private String positionUrl;
    private Long jobId;
    private String jobName;
    private String jobUrl;
    private String jobHtmlUrl;
    private GitHubConcurrencyGroupMemberStatus status;

    private GitHubConcurrencyGroupRunMemberBuilder() {}

    public static GitHubConcurrencyGroupRunMemberBuilder builder() {
        return new GitHubConcurrencyGroupRunMemberBuilder();
    }

    public static GitHubConcurrencyGroupRunMemberBuilder builder(final GitHubConcurrencyGroupRunMember from) {
        return new GitHubConcurrencyGroupRunMemberBuilder()
                .runId(from.runId())
                .runName(from.runName())
                .runUrl(from.runUrl())
                .runHtmlUrl(from.runHtmlUrl())
                .position(from.position())
                .positionUrl(from.positionUrl())
                .jobId(from.jobId())
                .jobName(from.jobName())
                .jobUrl(from.jobUrl())
                .jobHtmlUrl(from.jobHtmlUrl())
                .status(from.status());
    }

    public GitHubConcurrencyGroupRunMemberBuilder runId(final long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder runName(final String runName) {
        this.runName = runName;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder runHtmlUrl(final String runHtmlUrl) {
        this.runHtmlUrl = runHtmlUrl;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder position(final int position) {
        this.position = position;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder positionUrl(final String positionUrl) {
        this.positionUrl = positionUrl;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder jobId(final Long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder jobName(final String jobName) {
        this.jobName = jobName;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder jobUrl(final String jobUrl) {
        this.jobUrl = jobUrl;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder jobHtmlUrl(final String jobHtmlUrl) {
        this.jobHtmlUrl = jobHtmlUrl;
        return this;
    }

    public GitHubConcurrencyGroupRunMemberBuilder status(final GitHubConcurrencyGroupMemberStatus status) {
        this.status = status;
        return this;
    }

    public GitHubConcurrencyGroupRunMember build() {
        return new GitHubConcurrencyGroupRunMember(runId, runName, runUrl, runHtmlUrl, position, positionUrl, jobId, jobName, jobUrl, jobHtmlUrl, status);
    }
}
