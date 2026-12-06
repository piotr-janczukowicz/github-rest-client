package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSuggestionsFilterBuilder {

    private GitHubListIssueSuggestionsState state;
    private GitHubIssueSuggestionAction action;

    private GitHubListSuggestionsFilterBuilder() {}

    public static GitHubListSuggestionsFilterBuilder builder() {
        return new GitHubListSuggestionsFilterBuilder();
    }

    public static GitHubListSuggestionsFilterBuilder builder(final GitHubListSuggestionsFilter from) {
        return new GitHubListSuggestionsFilterBuilder()
                .state(from.state())
                .action(from.action());
    }

    public GitHubListSuggestionsFilterBuilder state(final GitHubListIssueSuggestionsState state) {
        this.state = state;
        return this;
    }

    public GitHubListSuggestionsFilterBuilder action(final GitHubIssueSuggestionAction action) {
        this.action = action;
        return this;
    }

    public GitHubListSuggestionsFilter build() {
        return new GitHubListSuggestionsFilter(state, action);
    }
}
