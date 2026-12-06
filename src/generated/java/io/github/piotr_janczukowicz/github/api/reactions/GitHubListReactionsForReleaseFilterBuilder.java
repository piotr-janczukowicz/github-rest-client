package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListReactionsForReleaseFilterBuilder {

    private GitHubReleaseReactionContent content;

    private GitHubListReactionsForReleaseFilterBuilder() {}

    public static GitHubListReactionsForReleaseFilterBuilder builder() {
        return new GitHubListReactionsForReleaseFilterBuilder();
    }

    public static GitHubListReactionsForReleaseFilterBuilder builder(final GitHubListReactionsForReleaseFilter from) {
        return new GitHubListReactionsForReleaseFilterBuilder()
                .content(from.content());
    }

    public GitHubListReactionsForReleaseFilterBuilder content(final GitHubReleaseReactionContent content) {
        this.content = content;
        return this;
    }

    public GitHubListReactionsForReleaseFilter build() {
        return new GitHubListReactionsForReleaseFilter(content);
    }
}
