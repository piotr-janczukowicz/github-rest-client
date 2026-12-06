package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubPendingDeploymentBuilder {

    private GitHubPendingDeploymentEnvironment environment;
    private int waitTimer;
    private Instant waitTimerStartedAt;
    private boolean currentUserCanApprove;
    private List<GitHubPendingDeploymentReviewerEntry> reviewers;

    private GitHubPendingDeploymentBuilder() {}

    public static GitHubPendingDeploymentBuilder builder() {
        return new GitHubPendingDeploymentBuilder();
    }

    public static GitHubPendingDeploymentBuilder builder(final GitHubPendingDeployment from) {
        return new GitHubPendingDeploymentBuilder()
                .environment(from.environment())
                .waitTimer(from.waitTimer())
                .waitTimerStartedAt(from.waitTimerStartedAt())
                .currentUserCanApprove(from.currentUserCanApprove())
                .reviewers(from.reviewers());
    }

    public GitHubPendingDeploymentBuilder environment(final GitHubPendingDeploymentEnvironment environment) {
        this.environment = environment;
        return this;
    }

    public GitHubPendingDeploymentBuilder waitTimer(final int waitTimer) {
        this.waitTimer = waitTimer;
        return this;
    }

    public GitHubPendingDeploymentBuilder waitTimerStartedAt(final Instant waitTimerStartedAt) {
        this.waitTimerStartedAt = waitTimerStartedAt;
        return this;
    }

    public GitHubPendingDeploymentBuilder currentUserCanApprove(final boolean currentUserCanApprove) {
        this.currentUserCanApprove = currentUserCanApprove;
        return this;
    }

    public GitHubPendingDeploymentBuilder reviewers(final List<GitHubPendingDeploymentReviewerEntry> reviewers) {
        this.reviewers = reviewers;
        return this;
    }

    public GitHubPendingDeployment build() {
        return new GitHubPendingDeployment(environment, waitTimer, waitTimerStartedAt, currentUserCanApprove, reviewers);
    }
}
