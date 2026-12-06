package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReRunJobForWorkflowRunPayloadBuilder {

    private Boolean enableDebugLogging;
    private Boolean enableDebugger;

    private GitHubReRunJobForWorkflowRunPayloadBuilder() {}

    public static GitHubReRunJobForWorkflowRunPayloadBuilder builder() {
        return new GitHubReRunJobForWorkflowRunPayloadBuilder();
    }

    public static GitHubReRunJobForWorkflowRunPayloadBuilder builder(final GitHubReRunJobForWorkflowRunPayload from) {
        return new GitHubReRunJobForWorkflowRunPayloadBuilder()
                .enableDebugLogging(from.enableDebugLogging())
                .enableDebugger(from.enableDebugger());
    }

    public GitHubReRunJobForWorkflowRunPayloadBuilder enableDebugLogging(final Boolean enableDebugLogging) {
        this.enableDebugLogging = enableDebugLogging;
        return this;
    }

    public GitHubReRunJobForWorkflowRunPayloadBuilder enableDebugger(final Boolean enableDebugger) {
        this.enableDebugger = enableDebugger;
        return this;
    }

    public GitHubReRunJobForWorkflowRunPayload build() {
        return new GitHubReRunJobForWorkflowRunPayload(enableDebugLogging, enableDebugger);
    }
}
