package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder {

    private String visibleToRepository;

    private GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder() {}

    public static GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder builder() {
        return new GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder();
    }

    public static GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder builder(final GitHubListSelfHostedRunnerGroupsForOrgFilter from) {
        return new GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder()
                .visibleToRepository(from.visibleToRepository());
    }

    public GitHubListSelfHostedRunnerGroupsForOrgFilterBuilder visibleToRepository(final String visibleToRepository) {
        this.visibleToRepository = visibleToRepository;
        return this;
    }

    public GitHubListSelfHostedRunnerGroupsForOrgFilter build() {
        return new GitHubListSelfHostedRunnerGroupsForOrgFilter(visibleToRepository);
    }
}
