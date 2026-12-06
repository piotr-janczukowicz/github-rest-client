package io.github.piotr_janczukowicz.github.api.pullrequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPullRequestStackRefBaseBuilder {

    private String ref;

    private GitHubPullRequestStackRefBaseBuilder() {}

    public static GitHubPullRequestStackRefBaseBuilder builder() {
        return new GitHubPullRequestStackRefBaseBuilder();
    }

    public static GitHubPullRequestStackRefBaseBuilder builder(final GitHubPullRequestStackRefBase from) {
        return new GitHubPullRequestStackRefBaseBuilder()
                .ref(from.ref());
    }

    public GitHubPullRequestStackRefBaseBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitHubPullRequestStackRefBase build() {
        return new GitHubPullRequestStackRefBase(ref);
    }
}
