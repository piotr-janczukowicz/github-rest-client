package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestStackBaseBuilder {

    private String ref;
    private String sha;

    private GitHubPullRequestStackBaseBuilder() {}

    public static GitHubPullRequestStackBaseBuilder builder() {
        return new GitHubPullRequestStackBaseBuilder();
    }

    public static GitHubPullRequestStackBaseBuilder builder(final GitHubPullRequestStackBase from) {
        return new GitHubPullRequestStackBaseBuilder()
                .ref(from.ref())
                .sha(from.sha());
    }

    public GitHubPullRequestStackBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPullRequestStackBaseBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPullRequestStackBase build() {
        return new GitHubPullRequestStackBase(ref, sha);
    }
}
