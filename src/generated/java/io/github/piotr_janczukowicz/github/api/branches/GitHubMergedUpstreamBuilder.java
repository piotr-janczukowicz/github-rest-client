package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubMergedUpstreamBuilder {

    private String message;
    private GitHubMergedUpstreamMergeType mergeType;
    private String baseBranch;

    private GitHubMergedUpstreamBuilder() {}

    public static GitHubMergedUpstreamBuilder builder() {
        return new GitHubMergedUpstreamBuilder();
    }

    public static GitHubMergedUpstreamBuilder builder(final GitHubMergedUpstream from) {
        return new GitHubMergedUpstreamBuilder()
                .message(from.message())
                .mergeType(from.mergeType())
                .baseBranch(from.baseBranch());
    }

    public GitHubMergedUpstreamBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubMergedUpstreamBuilder mergeType(final GitHubMergedUpstreamMergeType mergeType) {
        this.mergeType = mergeType;
        return this;
    }

    public GitHubMergedUpstreamBuilder baseBranch(final String baseBranch) {
        this.baseBranch = baseBranch;
        return this;
    }

    public GitHubMergedUpstream build() {
        return new GitHubMergedUpstream(message, mergeType, baseBranch);
    }
}
