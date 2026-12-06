package io.github.piotr_janczukowicz.github.api.gists;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGistCommitChangeStatusBuilder {

    private Integer total;
    private Integer additions;
    private Integer deletions;

    private GitHubGistCommitChangeStatusBuilder() {}

    public static GitHubGistCommitChangeStatusBuilder builder() {
        return new GitHubGistCommitChangeStatusBuilder();
    }

    public static GitHubGistCommitChangeStatusBuilder builder(final GitHubGistCommitChangeStatus from) {
        return new GitHubGistCommitChangeStatusBuilder()
                .total(from.total())
                .additions(from.additions())
                .deletions(from.deletions());
    }

    public GitHubGistCommitChangeStatusBuilder total(final Integer total) {
        this.total = total;
        return this;
    }

    public GitHubGistCommitChangeStatusBuilder additions(final Integer additions) {
        this.additions = additions;
        return this;
    }

    public GitHubGistCommitChangeStatusBuilder deletions(final Integer deletions) {
        this.deletions = deletions;
        return this;
    }

    public GitHubGistCommitChangeStatus build() {
        return new GitHubGistCommitChangeStatus(total, additions, deletions);
    }
}
