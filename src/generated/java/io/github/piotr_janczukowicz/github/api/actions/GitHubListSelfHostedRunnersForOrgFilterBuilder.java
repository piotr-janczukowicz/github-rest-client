package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSelfHostedRunnersForOrgFilterBuilder {

    private String name;

    private GitHubListSelfHostedRunnersForOrgFilterBuilder() {}

    public static GitHubListSelfHostedRunnersForOrgFilterBuilder builder() {
        return new GitHubListSelfHostedRunnersForOrgFilterBuilder();
    }

    public static GitHubListSelfHostedRunnersForOrgFilterBuilder builder(final GitHubListSelfHostedRunnersForOrgFilter from) {
        return new GitHubListSelfHostedRunnersForOrgFilterBuilder()
                .name(from.name());
    }

    public GitHubListSelfHostedRunnersForOrgFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListSelfHostedRunnersForOrgFilter build() {
        return new GitHubListSelfHostedRunnersForOrgFilter(name);
    }
}
