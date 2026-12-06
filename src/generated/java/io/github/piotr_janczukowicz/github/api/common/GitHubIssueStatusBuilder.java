package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueStatusBuilder {

    private long id;
    private String name;
    private String category;

    private GitHubIssueStatusBuilder() {}

    public static GitHubIssueStatusBuilder builder() {
        return new GitHubIssueStatusBuilder();
    }

    public static GitHubIssueStatusBuilder builder(final GitHubIssueStatus from) {
        return new GitHubIssueStatusBuilder()
                .id(from.id())
                .name(from.name())
                .category(from.category());
    }

    public GitHubIssueStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueStatusBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubIssueStatus build() {
        return new GitHubIssueStatus(id, name, category);
    }
}
