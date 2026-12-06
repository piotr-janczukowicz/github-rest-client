package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubRepositoryRulesetBypassActorBuilder {

    private OptionalNull<Long> actorId;
    private GitHubRepositoryRulesetBypassActorType actorType;
    private GitHubRepositoryRulesetBypassMode bypassMode;

    private GitHubRepositoryRulesetBypassActorBuilder() {}

    public static GitHubRepositoryRulesetBypassActorBuilder builder() {
        return new GitHubRepositoryRulesetBypassActorBuilder();
    }

    public static GitHubRepositoryRulesetBypassActorBuilder builder(final GitHubRepositoryRulesetBypassActor from) {
        return new GitHubRepositoryRulesetBypassActorBuilder()
                .actorId(from.actorId())
                .actorType(from.actorType())
                .bypassMode(from.bypassMode());
    }

    public GitHubRepositoryRulesetBypassActorBuilder actorId(final OptionalNull<Long> actorId) {
        this.actorId = actorId;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorBuilder actorType(final GitHubRepositoryRulesetBypassActorType actorType) {
        this.actorType = actorType;
        return this;
    }

    public GitHubRepositoryRulesetBypassActorBuilder bypassMode(final GitHubRepositoryRulesetBypassMode bypassMode) {
        this.bypassMode = bypassMode;
        return this;
    }

    public GitHubRepositoryRulesetBypassActor build() {
        return new GitHubRepositoryRulesetBypassActor(actorId, actorType, bypassMode);
    }
}
