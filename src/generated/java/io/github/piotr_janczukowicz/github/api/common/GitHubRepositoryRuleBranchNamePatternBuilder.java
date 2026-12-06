package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleBranchNamePatternBuilder {

    private GitHubRepositoryRuleBranchNamePatternType type;
    private GitHubRepositoryRuleBranchNamePatternParameters parameters;

    private GitHubRepositoryRuleBranchNamePatternBuilder() {}

    public static GitHubRepositoryRuleBranchNamePatternBuilder builder() {
        return new GitHubRepositoryRuleBranchNamePatternBuilder();
    }

    public static GitHubRepositoryRuleBranchNamePatternBuilder builder(final GitHubRepositoryRuleBranchNamePattern from) {
        return new GitHubRepositoryRuleBranchNamePatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleBranchNamePatternBuilder type(final GitHubRepositoryRuleBranchNamePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePatternBuilder parameters(final GitHubRepositoryRuleBranchNamePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleBranchNamePattern build() {
        return new GitHubRepositoryRuleBranchNamePattern(type, parameters);
    }
}
