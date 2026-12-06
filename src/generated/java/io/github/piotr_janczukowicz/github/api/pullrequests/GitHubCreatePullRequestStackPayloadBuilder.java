package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreatePullRequestStackPayloadBuilder {

    private List<Integer> pullRequests;

    private GitHubCreatePullRequestStackPayloadBuilder() {}

    public static GitHubCreatePullRequestStackPayloadBuilder builder() {
        return new GitHubCreatePullRequestStackPayloadBuilder();
    }

    public static GitHubCreatePullRequestStackPayloadBuilder builder(final GitHubCreatePullRequestStackPayload from) {
        return new GitHubCreatePullRequestStackPayloadBuilder()
                .pullRequests(from.pullRequests());
    }

    public GitHubCreatePullRequestStackPayloadBuilder pullRequests(final List<Integer> pullRequests) {
        this.pullRequests = pullRequests;
        return this;
    }

    public GitHubCreatePullRequestStackPayload build() {
        return new GitHubCreatePullRequestStackPayload(pullRequests);
    }
}
