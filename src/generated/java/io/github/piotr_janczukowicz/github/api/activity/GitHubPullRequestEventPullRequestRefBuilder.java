package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;

@Generated
public final class GitHubPullRequestEventPullRequestRefBuilder {

    private String ref;
    private String sha;
    private GitHubPullRequestEventPullRequestRepo repo;
    private String label;
    private GitHubSimpleUser user;

    private GitHubPullRequestEventPullRequestRefBuilder() {}

    public static GitHubPullRequestEventPullRequestRefBuilder builder() {
        return new GitHubPullRequestEventPullRequestRefBuilder();
    }

    public static GitHubPullRequestEventPullRequestRefBuilder builder(final GitHubPullRequestEventPullRequestRef from) {
        return new GitHubPullRequestEventPullRequestRefBuilder()
                .ref(from.ref())
                .sha(from.sha())
                .repo(from.repo())
                .label(from.label())
                .user(from.user());
    }

    public GitHubPullRequestEventPullRequestRefBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPullRequestEventPullRequestRefBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitHubPullRequestEventPullRequestRefBuilder repo(final GitHubPullRequestEventPullRequestRepo repo) {
        this.repo = repo;
        return this;
    }

    public GitHubPullRequestEventPullRequestRefBuilder label(final String label) {
        this.label = label;
        return this;
    }

    public GitHubPullRequestEventPullRequestRefBuilder user(final GitHubSimpleUser user) {
        this.user = user;
        return this;
    }

    public GitHubPullRequestEventPullRequestRef build() {
        return new GitHubPullRequestEventPullRequestRef(ref, sha, repo, label, user);
    }
}
