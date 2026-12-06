package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergeUpstreamPayloadBuilder {

    private String branch;

    private GitHubMergeUpstreamPayloadBuilder() {}

    public static GitHubMergeUpstreamPayloadBuilder builder() {
        return new GitHubMergeUpstreamPayloadBuilder();
    }

    public static GitHubMergeUpstreamPayloadBuilder builder(final GitHubMergeUpstreamPayload from) {
        return new GitHubMergeUpstreamPayloadBuilder()
                .branch(from.branch());
    }

    public GitHubMergeUpstreamPayloadBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubMergeUpstreamPayload build() {
        return new GitHubMergeUpstreamPayload(branch);
    }
}
