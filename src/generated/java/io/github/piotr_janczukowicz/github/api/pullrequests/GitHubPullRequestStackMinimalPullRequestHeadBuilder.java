package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestStackMinimalPullRequestHeadBuilder {

    private String ref;
    private String sha;

    private GitHubPullRequestStackMinimalPullRequestHeadBuilder() {}

    public static GitHubPullRequestStackMinimalPullRequestHeadBuilder builder() {
        return new GitHubPullRequestStackMinimalPullRequestHeadBuilder();
    }

    public static GitHubPullRequestStackMinimalPullRequestHeadBuilder builder(final GitHubPullRequestStackMinimalPullRequestHead from) {
        return new GitHubPullRequestStackMinimalPullRequestHeadBuilder()
                .ref(from.ref())
                .sha(from.sha());
    }

    public GitHubPullRequestStackMinimalPullRequestHeadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPullRequestStackMinimalPullRequestHeadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPullRequestStackMinimalPullRequestHead build() {
        return new GitHubPullRequestStackMinimalPullRequestHead(ref, sha);
    }
}
