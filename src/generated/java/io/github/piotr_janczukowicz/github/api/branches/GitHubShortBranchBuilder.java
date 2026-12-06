package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubShortBranchBuilder {

    private String name;
    private GitHubShortBranchCommit commit;
    private boolean isProtected;
    private GitHubBranchProtection protection;
    private String protectionUrl;

    private GitHubShortBranchBuilder() {}

    public static GitHubShortBranchBuilder builder() {
        return new GitHubShortBranchBuilder();
    }

    public static GitHubShortBranchBuilder builder(final GitHubShortBranch from) {
        return new GitHubShortBranchBuilder()
                .name(from.name())
                .commit(from.commit())
                .isProtected(from.isProtected())
                .protection(from.protection())
                .protectionUrl(from.protectionUrl());
    }

    public GitHubShortBranchBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubShortBranchBuilder commit(final GitHubShortBranchCommit commit) {
        this.commit = commit;
        return this;
    }

    public GitHubShortBranchBuilder isProtected(final boolean isProtected) {
        this.isProtected = isProtected;
        return this;
    }

    public GitHubShortBranchBuilder protection(final GitHubBranchProtection protection) {
        this.protection = protection;
        return this;
    }

    public GitHubShortBranchBuilder protectionUrl(final String protectionUrl) {
        this.protectionUrl = protectionUrl;
        return this;
    }

    public GitHubShortBranch build() {
        return new GitHubShortBranch(name, commit, isProtected, protection, protectionUrl);
    }
}
