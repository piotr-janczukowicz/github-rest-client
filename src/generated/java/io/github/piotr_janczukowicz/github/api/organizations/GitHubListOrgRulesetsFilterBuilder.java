package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubListOrgRulesetsFilterBuilder {

    private String targets;

    private GitHubListOrgRulesetsFilterBuilder() {}

    public static GitHubListOrgRulesetsFilterBuilder builder() {
        return new GitHubListOrgRulesetsFilterBuilder();
    }

    public static GitHubListOrgRulesetsFilterBuilder builder(final GitHubListOrgRulesetsFilter from) {
        return new GitHubListOrgRulesetsFilterBuilder()
                .targets(from.targets());
    }

    public GitHubListOrgRulesetsFilterBuilder targets(final String targets) {
        this.targets = targets;
        return this;
    }

    public GitHubListOrgRulesetsFilter build() {
        return new GitHubListOrgRulesetsFilter(targets);
    }
}
