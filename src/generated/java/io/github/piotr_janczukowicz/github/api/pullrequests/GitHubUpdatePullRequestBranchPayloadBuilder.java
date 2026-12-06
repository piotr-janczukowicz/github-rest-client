package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdatePullRequestBranchPayloadBuilder {

    private String expectedHeadSha;

    private GitHubUpdatePullRequestBranchPayloadBuilder() {}

    public static GitHubUpdatePullRequestBranchPayloadBuilder builder() {
        return new GitHubUpdatePullRequestBranchPayloadBuilder();
    }

    public static GitHubUpdatePullRequestBranchPayloadBuilder builder(final GitHubUpdatePullRequestBranchPayload from) {
        return new GitHubUpdatePullRequestBranchPayloadBuilder()
                .expectedHeadSha(from.expectedHeadSha());
    }

    public GitHubUpdatePullRequestBranchPayloadBuilder expectedHeadSha(final String expectedHeadSha) {
        this.expectedHeadSha = expectedHeadSha;
        return this;
    }

    public GitHubUpdatePullRequestBranchPayload build() {
        return new GitHubUpdatePullRequestBranchPayload(expectedHeadSha);
    }
}
