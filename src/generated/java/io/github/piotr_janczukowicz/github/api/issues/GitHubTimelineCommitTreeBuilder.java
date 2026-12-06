package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTimelineCommitTreeBuilder {

    private String sha;
    private String url;

    private GitHubTimelineCommitTreeBuilder() {}

    public static GitHubTimelineCommitTreeBuilder builder() {
        return new GitHubTimelineCommitTreeBuilder();
    }

    public static GitHubTimelineCommitTreeBuilder builder(final GitHubTimelineCommitTree from) {
        return new GitHubTimelineCommitTreeBuilder()
                .sha(from.sha())
                .url(from.url());
    }

    public GitHubTimelineCommitTreeBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubTimelineCommitTreeBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTimelineCommitTree build() {
        return new GitHubTimelineCommitTree(sha, url);
    }
}
