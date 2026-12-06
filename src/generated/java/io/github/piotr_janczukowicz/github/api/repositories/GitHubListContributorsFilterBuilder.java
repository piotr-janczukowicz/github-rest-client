package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListContributorsFilterBuilder {

    private String anon;

    private GitHubListContributorsFilterBuilder() {}

    public static GitHubListContributorsFilterBuilder builder() {
        return new GitHubListContributorsFilterBuilder();
    }

    public static GitHubListContributorsFilterBuilder builder(final GitHubListContributorsFilter from) {
        return new GitHubListContributorsFilterBuilder()
                .anon(from.anon());
    }

    public GitHubListContributorsFilterBuilder anon(final String anon) {
        this.anon = anon;
        return this;
    }

    public GitHubListContributorsFilter build() {
        return new GitHubListContributorsFilter(anon);
    }
}
