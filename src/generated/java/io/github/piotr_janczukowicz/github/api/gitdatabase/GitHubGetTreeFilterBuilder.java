package io.github.piotr_janczukowicz.github.api.gitdatabase;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetTreeFilterBuilder {

    private String recursive;

    private GitHubGetTreeFilterBuilder() {}

    public static GitHubGetTreeFilterBuilder builder() {
        return new GitHubGetTreeFilterBuilder();
    }

    public static GitHubGetTreeFilterBuilder builder(final GitHubGetTreeFilter from) {
        return new GitHubGetTreeFilterBuilder()
                .recursive(from.recursive());
    }

    public GitHubGetTreeFilterBuilder recursive(final String recursive) {
        this.recursive = recursive;
        return this;
    }

    public GitHubGetTreeFilter build() {
        return new GitHubGetTreeFilter(recursive);
    }
}
