package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubPagesSourceBuilder {

    private String branch;
    private String path;

    private GitHubPagesSourceBuilder() {}

    public static GitHubPagesSourceBuilder builder() {
        return new GitHubPagesSourceBuilder();
    }

    public static GitHubPagesSourceBuilder builder(final GitHubPagesSource from) {
        return new GitHubPagesSourceBuilder()
                .branch(from.branch())
                .path(from.path());
    }

    public GitHubPagesSourceBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubPagesSourceBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitHubPagesSource build() {
        return new GitHubPagesSource(branch, path);
    }
}
