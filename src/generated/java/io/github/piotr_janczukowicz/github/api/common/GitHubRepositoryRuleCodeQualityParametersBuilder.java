package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCodeQualityParametersBuilder {

    private GitHubRepositoryRuleCodeQualitySeverity severity;

    private GitHubRepositoryRuleCodeQualityParametersBuilder() {}

    public static GitHubRepositoryRuleCodeQualityParametersBuilder builder() {
        return new GitHubRepositoryRuleCodeQualityParametersBuilder();
    }

    public static GitHubRepositoryRuleCodeQualityParametersBuilder builder(final GitHubRepositoryRuleCodeQualityParameters from) {
        return new GitHubRepositoryRuleCodeQualityParametersBuilder()
                .severity(from.severity());
    }

    public GitHubRepositoryRuleCodeQualityParametersBuilder severity(final GitHubRepositoryRuleCodeQualitySeverity severity) {
        this.severity = severity;
        return this;
    }

    public GitHubRepositoryRuleCodeQualityParameters build() {
        return new GitHubRepositoryRuleCodeQualityParameters(severity);
    }
}
