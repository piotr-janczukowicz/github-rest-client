package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubWorkflowDispatchResponseBuilder {

    private long workflowRunId;
    private String runUrl;
    private String htmlUrl;

    private GitHubWorkflowDispatchResponseBuilder() {}

    public static GitHubWorkflowDispatchResponseBuilder builder() {
        return new GitHubWorkflowDispatchResponseBuilder();
    }

    public static GitHubWorkflowDispatchResponseBuilder builder(final GitHubWorkflowDispatchResponse from) {
        return new GitHubWorkflowDispatchResponseBuilder()
                .workflowRunId(from.workflowRunId())
                .runUrl(from.runUrl())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubWorkflowDispatchResponseBuilder workflowRunId(final long workflowRunId) {
        this.workflowRunId = workflowRunId;
        return this;
    }

    public GitHubWorkflowDispatchResponseBuilder runUrl(final String runUrl) {
        this.runUrl = runUrl;
        return this;
    }

    public GitHubWorkflowDispatchResponseBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubWorkflowDispatchResponse build() {
        return new GitHubWorkflowDispatchResponse(workflowRunId, runUrl, htmlUrl);
    }
}
