package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTimelineCommitParentBuilder {

    private String sha;
    private String url;
    private String htmlUrl;

    private GitHubTimelineCommitParentBuilder() {}

    public static GitHubTimelineCommitParentBuilder builder() {
        return new GitHubTimelineCommitParentBuilder();
    }

    public static GitHubTimelineCommitParentBuilder builder(final GitHubTimelineCommitParent from) {
        return new GitHubTimelineCommitParentBuilder()
                .sha(from.sha())
                .url(from.url())
                .htmlUrl(from.htmlUrl());
    }

    public GitHubTimelineCommitParentBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubTimelineCommitParentBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubTimelineCommitParentBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubTimelineCommitParent build() {
        return new GitHubTimelineCommitParent(sha, url, htmlUrl);
    }
}
