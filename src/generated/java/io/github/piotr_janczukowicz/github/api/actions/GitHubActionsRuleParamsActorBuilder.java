package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsRuleParamsActorBuilder {

    private long id;
    private GitHubActionsRuleParamsActorType type;

    private GitHubActionsRuleParamsActorBuilder() {}

    public static GitHubActionsRuleParamsActorBuilder builder() {
        return new GitHubActionsRuleParamsActorBuilder();
    }

    public static GitHubActionsRuleParamsActorBuilder builder(final GitHubActionsRuleParamsActor from) {
        return new GitHubActionsRuleParamsActorBuilder()
                .id(from.id())
                .type(from.type());
    }

    public GitHubActionsRuleParamsActorBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubActionsRuleParamsActorBuilder type(final GitHubActionsRuleParamsActorType type) {
        this.type = type;
        return this;
    }

    public GitHubActionsRuleParamsActor build() {
        return new GitHubActionsRuleParamsActor(id, type);
    }
}
