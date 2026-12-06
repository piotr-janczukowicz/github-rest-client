package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleCommitMessagePatternBuilder {

    private GitHubRepositoryRuleCommitMessagePatternType type;
    private GitHubRepositoryRuleCommitMessagePatternParameters parameters;

    private GitHubRepositoryRuleCommitMessagePatternBuilder() {}

    public static GitHubRepositoryRuleCommitMessagePatternBuilder builder() {
        return new GitHubRepositoryRuleCommitMessagePatternBuilder();
    }

    public static GitHubRepositoryRuleCommitMessagePatternBuilder builder(final GitHubRepositoryRuleCommitMessagePattern from) {
        return new GitHubRepositoryRuleCommitMessagePatternBuilder()
                .type(from.type())
                .parameters(from.parameters());
    }

    public GitHubRepositoryRuleCommitMessagePatternBuilder type(final GitHubRepositoryRuleCommitMessagePatternType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePatternBuilder parameters(final GitHubRepositoryRuleCommitMessagePatternParameters parameters) {
        this.parameters = parameters;
        return this;
    }

    public GitHubRepositoryRuleCommitMessagePattern build() {
        return new GitHubRepositoryRuleCommitMessagePattern(type, parameters);
    }
}
