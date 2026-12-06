package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCodeQualityBuilder {

    private GitHubRepositoryRuleCodeQualityType type;
    private GitHubRepositoryRuleCodeQualityParameters parameters;

    private GitHubRepositoryRuleCodeQualityBuilder() {}

    public static GitHubRepositoryRuleCodeQualityBuilder builder() {
        return new GitHubRepositoryRuleCodeQualityBuilder();
    }

    public static GitHubRepositoryRuleCodeQualityBuilder builder(final GitHubRepositoryRuleCodeQuality from) {
        return new GitHubRepositoryRuleCodeQualityBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleCodeQualityBuilder type(final GitHubRepositoryRuleCodeQualityType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCodeQualityBuilder parameters(final GitHubRepositoryRuleCodeQualityParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCodeQuality build() {
        return new GitHubRepositoryRuleCodeQuality(type, parameters);
    }
}
