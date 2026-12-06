package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleRequiredLinearHistoryBuilder {

    private GitHubRepositoryRuleRequiredLinearHistoryType type;

    private GitHubRepositoryRuleRequiredLinearHistoryBuilder() {}

    public static GitHubRepositoryRuleRequiredLinearHistoryBuilder builder() {
        return new GitHubRepositoryRuleRequiredLinearHistoryBuilder();
    }

    public static GitHubRepositoryRuleRequiredLinearHistoryBuilder builder(final GitHubRepositoryRuleRequiredLinearHistory from) {
        return new GitHubRepositoryRuleRequiredLinearHistoryBuilder()
                .type(from.type());
    }

    public GitHubRepositoryRuleRequiredLinearHistoryBuilder type(final GitHubRepositoryRuleRequiredLinearHistoryType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleRequiredLinearHistory build() {
        return new GitHubRepositoryRuleRequiredLinearHistory(type);
    }
}
