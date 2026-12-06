package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestBranchRefBuilder {

    private String label;
    private String ref;
    private GitHubRepository repo;
    private String sha;
    private GitHubSimpleUser user;

    private GitHubPullRequestBranchRefBuilder() {}

    public static GitHubPullRequestBranchRefBuilder builder() {
        return new GitHubPullRequestBranchRefBuilder();
    }

    public static GitHubPullRequestBranchRefBuilder builder(final GitHubPullRequestBranchRef from) {
        return new GitHubPullRequestBranchRefBuilder()
                .label(from.label())
                .ref(from.ref())
                .repo(from.repo())
                .sha(from.sha())
                .user(from.user());
    }

    public GitHubPullRequestBranchRefBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubPullRequestBranchRefBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPullRequestBranchRefBuilder repo(final GitHubRepository repo) {
        this.repo = repo;
        return this;
    }

    public GitHubPullRequestBranchRefBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPullRequestBranchRefBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestBranchRef build() {
        return new GitHubPullRequestBranchRef(label, ref, repo, sha, user);
    }
}
