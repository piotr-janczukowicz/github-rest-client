package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRequestCopilotCodeReviewPayloadBuilder {

    private String reviewEffort;

    private GitHubRequestCopilotCodeReviewPayloadBuilder() {}

    public static GitHubRequestCopilotCodeReviewPayloadBuilder builder() {
        return new GitHubRequestCopilotCodeReviewPayloadBuilder();
    }

    public static GitHubRequestCopilotCodeReviewPayloadBuilder builder(final GitHubRequestCopilotCodeReviewPayload from) {
        return new GitHubRequestCopilotCodeReviewPayloadBuilder()
                .reviewEffort(from.reviewEffort());
    }

    public GitHubRequestCopilotCodeReviewPayloadBuilder reviewEffort(final String reviewEffort) {
        this.reviewEffort = reviewEffort;
        return this;
    }

    public GitHubRequestCopilotCodeReviewPayload build() {
        return new GitHubRequestCopilotCodeReviewPayload(reviewEffort);
    }
}
