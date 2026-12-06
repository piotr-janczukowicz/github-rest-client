package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReRunWorkflowFailedJobsPayloadBuilder {

    private Boolean enableDebugLogging;

    private GitHubReRunWorkflowFailedJobsPayloadBuilder() {}

    public static GitHubReRunWorkflowFailedJobsPayloadBuilder builder() {
        return new GitHubReRunWorkflowFailedJobsPayloadBuilder();
    }

    public static GitHubReRunWorkflowFailedJobsPayloadBuilder builder(final GitHubReRunWorkflowFailedJobsPayload from) {
        return new GitHubReRunWorkflowFailedJobsPayloadBuilder()
                .enableDebugLogging(from.enableDebugLogging());
    }

    public GitHubReRunWorkflowFailedJobsPayloadBuilder enableDebugLogging(final Boolean enableDebugLogging) {
        this.enableDebugLogging = enableDebugLogging;
        return this;
    }

    public GitHubReRunWorkflowFailedJobsPayload build() {
        return new GitHubReRunWorkflowFailedJobsPayload(enableDebugLogging);
    }
}
