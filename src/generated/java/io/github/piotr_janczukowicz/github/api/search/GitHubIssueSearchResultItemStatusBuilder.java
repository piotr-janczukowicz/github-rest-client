package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubIssueSearchResultItemStatusBuilder {

    private long id;
    private String name;
    private String category;

    private GitHubIssueSearchResultItemStatusBuilder() {}

    public static GitHubIssueSearchResultItemStatusBuilder builder() {
        return new GitHubIssueSearchResultItemStatusBuilder();
    }

    public static GitHubIssueSearchResultItemStatusBuilder builder(final GitHubIssueSearchResultItemStatus from) {
        return new GitHubIssueSearchResultItemStatusBuilder()
                .id(from.id())
                .name(from.name())
                .category(from.category());
    }

    public GitHubIssueSearchResultItemStatusBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubIssueSearchResultItemStatusBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubIssueSearchResultItemStatusBuilder category(final String category) {
        this.category = category;
        return this;
    }

    public GitHubIssueSearchResultItemStatus build() {
        return new GitHubIssueSearchResultItemStatus(id, name, category);
    }
}
