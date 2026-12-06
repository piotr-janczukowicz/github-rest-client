package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGetRepoRuleSuiteFilterBuilder {

    private Boolean includeMetadata;

    private GitHubGetRepoRuleSuiteFilterBuilder() {}

    public static GitHubGetRepoRuleSuiteFilterBuilder builder() {
        return new GitHubGetRepoRuleSuiteFilterBuilder();
    }

    public static GitHubGetRepoRuleSuiteFilterBuilder builder(final GitHubGetRepoRuleSuiteFilter from) {
        return new GitHubGetRepoRuleSuiteFilterBuilder()
                .includeMetadata(from.includeMetadata());
    }

    public GitHubGetRepoRuleSuiteFilterBuilder includeMetadata(final Boolean includeMetadata) {
        this.includeMetadata = includeMetadata;
        return this;
    }

    public GitHubGetRepoRuleSuiteFilter build() {
        return new GitHubGetRepoRuleSuiteFilter(includeMetadata);
    }
}
