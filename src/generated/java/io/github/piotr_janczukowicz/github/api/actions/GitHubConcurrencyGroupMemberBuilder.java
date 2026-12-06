package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubConcurrencyGroupMemberBuilder {

    private long runId;
    private String runName;
    private String runUrl;
    private String runHtmlUrl;
    private Long jobId;
    private String jobName;
    private String jobUrl;
    private String jobHtmlUrl;
    private GitHubConcurrencyGroupMemberStatus status;

    private GitHubConcurrencyGroupMemberBuilder() {}

    public static GitHubConcurrencyGroupMemberBuilder builder() {
        return new GitHubConcurrencyGroupMemberBuilder();
    }

    public static GitHubConcurrencyGroupMemberBuilder builder(final GitHubConcurrencyGroupMember from) {
        return new GitHubConcurrencyGroupMemberBuilder()
                .runId(from.runId())
                .runName(from.runName())
                .runUrl(from.runUrl())
                .runHtmlUrl(from.runHtmlUrl())
                .jobId(from.jobId())
                .jobName(from.jobName())
                .jobUrl(from.jobUrl())
                .jobHtmlUrl(from.jobHtmlUrl())
                .status(from.status());
    }

    public GitHubConcurrencyGroupMemberBuilder runId(final long runId) {
        this.runId = runId;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder runName(final String runName) {
        this.runName = runName;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder runHtmlUrl(final String runHtmlUrl) {
        this.runHtmlUrl = runHtmlUrl;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder jobId(final Long jobId) {
        this.jobId = jobId;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder jobName(final String jobName) {
        this.jobName = jobName;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder jobUrl(final String jobUrl) {
        this.jobUrl = jobUrl;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder jobHtmlUrl(final String jobHtmlUrl) {
        this.jobHtmlUrl = jobHtmlUrl;
        return this;
    }

    public GitHubConcurrencyGroupMemberBuilder status(final GitHubConcurrencyGroupMemberStatus status) {
        this.status = status;
        return this;
    }

    public GitHubConcurrencyGroupMember build() {
        return new GitHubConcurrencyGroupMember(runId, runName, runUrl, runHtmlUrl, jobId, jobName, jobUrl, jobHtmlUrl, status);
    }
}
