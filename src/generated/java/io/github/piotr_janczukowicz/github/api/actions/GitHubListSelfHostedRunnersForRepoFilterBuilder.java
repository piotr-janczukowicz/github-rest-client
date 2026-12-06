package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSelfHostedRunnersForRepoFilterBuilder {

    private String name;

    private GitHubListSelfHostedRunnersForRepoFilterBuilder() {}

    public static GitHubListSelfHostedRunnersForRepoFilterBuilder builder() {
        return new GitHubListSelfHostedRunnersForRepoFilterBuilder();
    }

    public static GitHubListSelfHostedRunnersForRepoFilterBuilder builder(final GitHubListSelfHostedRunnersForRepoFilter from) {
        return new GitHubListSelfHostedRunnersForRepoFilterBuilder()
                .name(from.name());
    }

    public GitHubListSelfHostedRunnersForRepoFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListSelfHostedRunnersForRepoFilter build() {
        return new GitHubListSelfHostedRunnersForRepoFilter(name);
    }
}
