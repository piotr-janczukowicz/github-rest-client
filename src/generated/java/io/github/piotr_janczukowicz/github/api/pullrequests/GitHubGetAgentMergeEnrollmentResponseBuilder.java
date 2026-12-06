package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubGetAgentMergeEnrollmentResponseBuilder {

    private List<GitHubGetAgentMergeEnrollmentResponseAllowedAction> allowedActions;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubGetAgentMergeEnrollmentResponseUser user;

    private GitHubGetAgentMergeEnrollmentResponseBuilder() {}

    public static GitHubGetAgentMergeEnrollmentResponseBuilder builder() {
        return new GitHubGetAgentMergeEnrollmentResponseBuilder();
    }

    public static GitHubGetAgentMergeEnrollmentResponseBuilder builder(final GitHubGetAgentMergeEnrollmentResponse from) {
        return new GitHubGetAgentMergeEnrollmentResponseBuilder()
                .allowedActions(from.allowedActions())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .user(from.user());
    }

    public GitHubGetAgentMergeEnrollmentResponseBuilder allowedActions(final List<GitHubGetAgentMergeEnrollmentResponseAllowedAction> allowedActions) {
        this.allowedActions = allowedActions;
        return this;
    }

    public GitHubGetAgentMergeEnrollmentResponseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubGetAgentMergeEnrollmentResponseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubGetAgentMergeEnrollmentResponseBuilder user(final GitHubGetAgentMergeEnrollmentResponseUser user) {
        this.user = user;
        return this;
    }

    public GitHubGetAgentMergeEnrollmentResponse build() {
        return new GitHubGetAgentMergeEnrollmentResponse(allowedActions, createdAt, updatedAt, user);
    }
}
