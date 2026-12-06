package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestMinimalRefBuilder {

    private String ref;
    private String sha;
    private GitHubPullRequestMinimalRepo repo;

    private GitHubPullRequestMinimalRefBuilder() {}

    public static GitHubPullRequestMinimalRefBuilder builder() {
        return new GitHubPullRequestMinimalRefBuilder();
    }

    public static GitHubPullRequestMinimalRefBuilder builder(final GitHubPullRequestMinimalRef from) {
        return new GitHubPullRequestMinimalRefBuilder()
                .ref(from.ref())
                .sha(from.sha())
                .repo(from.repo());
    }

    public GitHubPullRequestMinimalRefBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPullRequestMinimalRefBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPullRequestMinimalRefBuilder repo(final GitHubPullRequestMinimalRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubPullRequestMinimalRef build() {
        return new GitHubPullRequestMinimalRef(ref, sha, repo);
    }
}
