package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubReviewPendingDeploymentsForRunPayloadBuilder {

    private List<Long> environmentIds;
    private GitHubReviewCustomGatesState state;
    private String comment;

    private GitHubReviewPendingDeploymentsForRunPayloadBuilder() {}

    public static GitHubReviewPendingDeploymentsForRunPayloadBuilder builder() {
        return new GitHubReviewPendingDeploymentsForRunPayloadBuilder();
    }

    public static GitHubReviewPendingDeploymentsForRunPayloadBuilder builder(final GitHubReviewPendingDeploymentsForRunPayload from) {
        return new GitHubReviewPendingDeploymentsForRunPayloadBuilder()
                .environmentIds(from.environmentIds())
                .state(from.state())
                .comment(from.comment());
    }

    public GitHubReviewPendingDeploymentsForRunPayloadBuilder environmentIds(final List<Long> environmentIds) {
        this.environmentIds = environmentIds;
        return this;
    }

    public GitHubReviewPendingDeploymentsForRunPayloadBuilder state(final GitHubReviewCustomGatesState state) {
        this.state = state;
        return this;
    }

    public GitHubReviewPendingDeploymentsForRunPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubReviewPendingDeploymentsForRunPayload build() {
        return new GitHubReviewPendingDeploymentsForRunPayload(environmentIds, state, comment);
    }
}
