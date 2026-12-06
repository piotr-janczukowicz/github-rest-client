package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetOrgRuleSuiteFilterBuilder {

    private Boolean includeMetadata;

    private GitHubGetOrgRuleSuiteFilterBuilder() {}

    public static GitHubGetOrgRuleSuiteFilterBuilder builder() {
        return new GitHubGetOrgRuleSuiteFilterBuilder();
    }

    public static GitHubGetOrgRuleSuiteFilterBuilder builder(final GitHubGetOrgRuleSuiteFilter from) {
        return new GitHubGetOrgRuleSuiteFilterBuilder()
                .includeMetadata(from.includeMetadata());
    }

    public GitHubGetOrgRuleSuiteFilterBuilder includeMetadata(final Boolean includeMetadata) {
        this.includeMetadata = includeMetadata;
        return this;
    }

    public GitHubGetOrgRuleSuiteFilter build() {
        return new GitHubGetOrgRuleSuiteFilter(includeMetadata);
    }
}
