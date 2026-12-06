package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleTagNamePatternBuilder {

    private GitHubRepositoryRuleTagNamePatternType type;
    private GitHubRepositoryRuleTagNamePatternParameters parameters;

    private GitHubRepositoryRuleTagNamePatternBuilder() {}

    public static GitHubRepositoryRuleTagNamePatternBuilder builder() {
        return new GitHubRepositoryRuleTagNamePatternBuilder();
    }

    public static GitHubRepositoryRuleTagNamePatternBuilder builder(final GitHubRepositoryRuleTagNamePattern from) {
        return new GitHubRepositoryRuleTagNamePatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleTagNamePatternBuilder type(final GitHubRepositoryRuleTagNamePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleTagNamePatternBuilder parameters(final GitHubRepositoryRuleTagNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleTagNamePattern build() {
        return new GitHubRepositoryRuleTagNamePattern(type, parameters);
    }
}
