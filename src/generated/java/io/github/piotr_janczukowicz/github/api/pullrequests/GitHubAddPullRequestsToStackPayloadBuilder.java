package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddPullRequestsToStackPayloadBuilder {

    private List<Integer> pullRequests;

    private GitHubAddPullRequestsToStackPayloadBuilder() {}

    public static GitHubAddPullRequestsToStackPayloadBuilder builder() {
        return new GitHubAddPullRequestsToStackPayloadBuilder();
    }

    public static GitHubAddPullRequestsToStackPayloadBuilder builder(final GitHubAddPullRequestsToStackPayload from) {
        return new GitHubAddPullRequestsToStackPayloadBuilder()
                .pullRequests(from.pullRequests());
    }

    public GitHubAddPullRequestsToStackPayloadBuilder pullRequests(final List<Integer> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubAddPullRequestsToStackPayload build() {
        return new GitHubAddPullRequestsToStackPayload(pullRequests);
    }
}
