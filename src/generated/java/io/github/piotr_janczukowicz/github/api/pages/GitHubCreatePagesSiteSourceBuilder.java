package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreatePagesSiteSourceBuilder {

    private String branch;
    private GitHubPagesSourcePath path;

    private GitHubCreatePagesSiteSourceBuilder() {}

    public static GitHubCreatePagesSiteSourceBuilder builder() {
        return new GitHubCreatePagesSiteSourceBuilder();
    }

    public static GitHubCreatePagesSiteSourceBuilder builder(final GitHubCreatePagesSiteSource from) {
        return new GitHubCreatePagesSiteSourceBuilder()
                .branch(from.branch())
                .path(from.path());
    }

    public GitHubCreatePagesSiteSourceBuilder branch(final String branch) {
        this.branch = branch;
        return this;
    }

    public GitHubCreatePagesSiteSourceBuilder path(final GitHubPagesSourcePath path) {
        this.path = path;
        return this;
    }

    public GitHubCreatePagesSiteSource build() {
        return new GitHubCreatePagesSiteSource(branch, path);
    }
}
