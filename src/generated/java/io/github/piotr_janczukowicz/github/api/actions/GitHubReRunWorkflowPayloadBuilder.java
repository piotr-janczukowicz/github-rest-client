package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubReRunWorkflowPayloadBuilder {

    private Boolean enableDebugLogging;

    private GitHubReRunWorkflowPayloadBuilder() {}

    public static GitHubReRunWorkflowPayloadBuilder builder() {
        return new GitHubReRunWorkflowPayloadBuilder();
    }

    public static GitHubReRunWorkflowPayloadBuilder builder(final GitHubReRunWorkflowPayload from) {
        return new GitHubReRunWorkflowPayloadBuilder()
                .enableDebugLogging(from.enableDebugLogging());
    }

    public GitHubReRunWorkflowPayloadBuilder enableDebugLogging(final Boolean enableDebugLogging) {
        this.enableDebugLogging = enableDebugLogging;
        return this;
    }

    public GitHubReRunWorkflowPayload build() {
        return new GitHubReRunWorkflowPayload(enableDebugLogging);
    }
}
