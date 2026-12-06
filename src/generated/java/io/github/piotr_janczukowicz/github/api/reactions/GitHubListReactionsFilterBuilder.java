package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListReactionsFilterBuilder {

    private GitHubReactionContent content;

    private GitHubListReactionsFilterBuilder() {}

    public static GitHubListReactionsFilterBuilder builder() {
        return new GitHubListReactionsFilterBuilder();
    }

    public static GitHubListReactionsFilterBuilder builder(final GitHubListReactionsFilter from) {
        return new GitHubListReactionsFilterBuilder()
                .content(from.content());
    }

    public GitHubListReactionsFilterBuilder content(final GitHubReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubListReactionsFilter build() {
        return new GitHubListReactionsFilter(content);
    }
}
