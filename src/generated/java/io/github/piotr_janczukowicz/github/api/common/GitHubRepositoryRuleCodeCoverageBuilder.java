package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCodeCoverageBuilder {

    private GitHubRepositoryRuleCodeCoverageType type;
    private GitHubRepositoryRuleCodeCoverageParameters parameters;

    private GitHubRepositoryRuleCodeCoverageBuilder() {}

    public static GitHubRepositoryRuleCodeCoverageBuilder builder() {
        return new GitHubRepositoryRuleCodeCoverageBuilder();
    }

    public static GitHubRepositoryRuleCodeCoverageBuilder builder(final GitHubRepositoryRuleCodeCoverage from) {
        return new GitHubRepositoryRuleCodeCoverageBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleCodeCoverageBuilder type(final GitHubRepositoryRuleCodeCoverageType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverageBuilder parameters(final GitHubRepositoryRuleCodeCoverageParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCodeCoverage build() {
        return new GitHubRepositoryRuleCodeCoverage(type, parameters);
    }
}
