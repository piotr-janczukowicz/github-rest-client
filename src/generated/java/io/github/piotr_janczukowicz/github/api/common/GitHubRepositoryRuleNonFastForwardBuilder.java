package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubRepositoryRuleNonFastForwardBuilder {

    private GitHubRepositoryRuleNonFastForwardType type;

    private GitHubRepositoryRuleNonFastForwardBuilder() {}

    public static GitHubRepositoryRuleNonFastForwardBuilder builder() {
        return new GitHubRepositoryRuleNonFastForwardBuilder();
    }

    public static GitHubRepositoryRuleNonFastForwardBuilder builder(final GitHubRepositoryRuleNonFastForward from) {
        return new GitHubRepositoryRuleNonFastForwardBuilder()
                .type(from.type());
    }

    public GitHubRepositoryRuleNonFastForwardBuilder type(final GitHubRepositoryRuleNonFastForwardType type) {
        this.type = type;
        return this;
    }

    public GitHubRepositoryRuleNonFastForward build() {
        return new GitHubRepositoryRuleNonFastForward(type);
    }
}
