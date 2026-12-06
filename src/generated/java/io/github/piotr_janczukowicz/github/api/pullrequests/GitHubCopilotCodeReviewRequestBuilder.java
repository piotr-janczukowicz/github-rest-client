package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotCodeReviewRequestBuilder {

    private String nodeId;
    private GitHubCopilotCodeReviewRequestState state;

    private GitHubCopilotCodeReviewRequestBuilder() {}

    public static GitHubCopilotCodeReviewRequestBuilder builder() {
        return new GitHubCopilotCodeReviewRequestBuilder();
    }

    public static GitHubCopilotCodeReviewRequestBuilder builder(final GitHubCopilotCodeReviewRequest from) {
        return new GitHubCopilotCodeReviewRequestBuilder()
                .nodeId(from.nodeId())
                .state(from.state());
    }

    public GitHubCopilotCodeReviewRequestBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubCopilotCodeReviewRequestBuilder state(final GitHubCopilotCodeReviewRequestState state) {
        this.state = state;
        return this;
    }

    public GitHubCopilotCodeReviewRequest build() {
        return new GitHubCopilotCodeReviewRequest(nodeId, state);
    }
}
