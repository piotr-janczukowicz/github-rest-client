package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCodeCoverageParametersBuilder {

    private Double maxCoverageDrop;
    private Double minimumCoverage;

    private GitHubRepositoryRuleCodeCoverageParametersBuilder() {}

    public static GitHubRepositoryRuleCodeCoverageParametersBuilder builder() {
        return new GitHubRepositoryRuleCodeCoverageParametersBuilder();
    }

    public static GitHubRepositoryRuleCodeCoverageParametersBuilder builder(final GitHubRepositoryRuleCodeCoverageParameters from) {
        return new GitHubRepositoryRuleCodeCoverageParametersBuilder()
                .maxCoverageDrop(from.maxCoverageDrop())
                .minimumCoverage(from.minimumCoverage());
    }

    public GitHubRepositoryRuleCodeCoverageParametersBuilder maxCoverageDrop(final Double maxCoverageDrop) {
        this.maxCoverageDrop = maxCoverageDrop;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageParametersBuilder minimumCoverage(final Double minimumCoverage) {
        this.minimumCoverage = minimumCoverage;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageParameters build() {
        return new GitHubRepositoryRuleCodeCoverageParameters(maxCoverageDrop, minimumCoverage);
    }
}
