package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsRuleRequireLockfileBuilder {

    private GitHubActionsRuleRequireLockfileType type;

    private GitHubActionsRuleRequireLockfileBuilder() {}

    public static GitHubActionsRuleRequireLockfileBuilder builder() {
        return new GitHubActionsRuleRequireLockfileBuilder();
    }

    public static GitHubActionsRuleRequireLockfileBuilder builder(final GitHubActionsRuleRequireLockfile from) {
        return new GitHubActionsRuleRequireLockfileBuilder()
                .type(from.type());
    }

    public GitHubActionsRuleRequireLockfileBuilder type(final GitHubActionsRuleRequireLockfileType type) {
        this.type = type;
        return this;
    }

    public GitHubActionsRuleRequireLockfile build() {
        return new GitHubActionsRuleRequireLockfile(type);
    }
}
