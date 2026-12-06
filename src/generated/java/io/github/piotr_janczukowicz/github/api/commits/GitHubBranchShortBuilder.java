package io.github.piotr_janczukowicz.github.api.commits;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchShortBuilder {

    private String name;
    private GitHubBranchShortCommit commit;
    private boolean isProtected;

    private GitHubBranchShortBuilder() {}

    public static GitHubBranchShortBuilder builder() {
        return new GitHubBranchShortBuilder();
    }

    public static GitHubBranchShortBuilder builder(final GitHubBranchShort from) {
        return new GitHubBranchShortBuilder()
                .name(from.name())
                .commit(from.commit())
                .isProtected(from.isProtected());
    }

    public GitHubBranchShortBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubBranchShortBuilder commit(final GitHubBranchShortCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubBranchShortBuilder isProtected(final boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubBranchShort build() {
        return new GitHubBranchShort(name, commit, isProtected);
    }
}
