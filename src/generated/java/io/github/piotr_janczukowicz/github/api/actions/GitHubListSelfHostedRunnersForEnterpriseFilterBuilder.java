package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListSelfHostedRunnersForEnterpriseFilterBuilder {

    private String name;

    private GitHubListSelfHostedRunnersForEnterpriseFilterBuilder() {}

    public static GitHubListSelfHostedRunnersForEnterpriseFilterBuilder builder() {
        return new GitHubListSelfHostedRunnersForEnterpriseFilterBuilder();
    }

    public static GitHubListSelfHostedRunnersForEnterpriseFilterBuilder builder(final GitHubListSelfHostedRunnersForEnterpriseFilter from) {
        return new GitHubListSelfHostedRunnersForEnterpriseFilterBuilder()
                .name(from.name());
    }

    public GitHubListSelfHostedRunnersForEnterpriseFilterBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubListSelfHostedRunnersForEnterpriseFilter build() {
        return new GitHubListSelfHostedRunnersForEnterpriseFilter(name);
    }
}
