package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPutAgentMergeEnrollmentResponseBuilder {

    private List<GitHubPutAgentMergeEnrollmentResponseAllowedAction> allowedActions;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubPutAgentMergeEnrollmentResponseUser user;

    private GitHubPutAgentMergeEnrollmentResponseBuilder() {}

    public static GitHubPutAgentMergeEnrollmentResponseBuilder builder() {
        return new GitHubPutAgentMergeEnrollmentResponseBuilder();
    }

    public static GitHubPutAgentMergeEnrollmentResponseBuilder builder(final GitHubPutAgentMergeEnrollmentResponse from) {
        return new GitHubPutAgentMergeEnrollmentResponseBuilder()
                .allowedActions(from.allowedActions())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .user(from.user());
    }

    public GitHubPutAgentMergeEnrollmentResponseBuilder allowedActions(final List<GitHubPutAgentMergeEnrollmentResponseAllowedAction> allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubPutAgentMergeEnrollmentResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubPutAgentMergeEnrollmentResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubPutAgentMergeEnrollmentResponseBuilder user(final GitHubPutAgentMergeEnrollmentResponseUser user) {
        this.user = user;
        return this;
    }

    public GitHubPutAgentMergeEnrollmentResponse build() {
        return new GitHubPutAgentMergeEnrollmentResponse(allowedActions, createdAt, updatedAt, user);
    }
}
