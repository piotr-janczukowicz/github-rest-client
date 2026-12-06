package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPagesSourceBranchAndPathBuilder {

    private String branch;
    private GitHubPagesSourcePath path;

    private GitHubPagesSourceBranchAndPathBuilder() {}

    public static GitHubPagesSourceBranchAndPathBuilder builder() {
        return new GitHubPagesSourceBranchAndPathBuilder();
    }

    public static GitHubPagesSourceBranchAndPathBuilder builder(final GitHubPagesSourceBranchAndPath from) {
        return new GitHubPagesSourceBranchAndPathBuilder()
                .branch(from.branch())
                .path(from.path());
    }

    public GitHubPagesSourceBranchAndPathBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubPagesSourceBranchAndPathBuilder path(final GitHubPagesSourcePath path) {
        this.path = path;
        return this;
    }

    public GitHubPagesSourceBranchAndPath build() {
        return new GitHubPagesSourceBranchAndPath(branch, path);
    }
}
