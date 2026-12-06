package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubFileCommitBuilder {

    private GitHubFileCommitContent content;
    private GitHubFileCommitResult commit;

    private GitHubFileCommitBuilder() {}

    public static GitHubFileCommitBuilder builder() {
        return new GitHubFileCommitBuilder();
    }

    public static GitHubFileCommitBuilder builder(final GitHubFileCommit from) {
        return new GitHubFileCommitBuilder()
                .content(from.content())
                .commit(from.commit());
    }

    public GitHubFileCommitBuilder content(final GitHubFileCommitContent content) {
        this.content = content;
        return this;
    }

    public GitHubFileCommitBuilder commit(final GitHubFileCommitResult commit) {
        this.commit = commit;
        return this;
    }

    public GitHubFileCommit build() {
        return new GitHubFileCommit(content, commit);
    }
}
