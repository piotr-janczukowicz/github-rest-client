package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder {

    private String visibleToOrganization;

    private GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder() {}

    public static GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder builder() {
        return new GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder();
    }

    public static GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder builder(final GitHubListSelfHostedRunnerGroupsForEnterpriseFilter from) {
        return new GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder()
                .visibleToOrganization(from.visibleToOrganization());
    }

    public GitHubListSelfHostedRunnerGroupsForEnterpriseFilterBuilder visibleToOrganization(final String visibleToOrganization) {
        this.visibleToOrganization = visibleToOrganization;
        return this;
    }

    public GitHubListSelfHostedRunnerGroupsForEnterpriseFilter build() {
        return new GitHubListSelfHostedRunnerGroupsForEnterpriseFilter(visibleToOrganization);
    }
}
