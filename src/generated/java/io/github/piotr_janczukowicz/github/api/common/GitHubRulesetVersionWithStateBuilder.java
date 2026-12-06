package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRulesetVersionWithStateBuilder {

    private long versionId;
    private GitHubRulesetVersionActor actor;
    private Instant updatedAt;
    private GitHubRepositoryRuleset state;

    private GitHubRulesetVersionWithStateBuilder() {}

    public static GitHubRulesetVersionWithStateBuilder builder() {
        return new GitHubRulesetVersionWithStateBuilder();
    }

    public static GitHubRulesetVersionWithStateBuilder builder(final GitHubRulesetVersionWithState from) {
        return new GitHubRulesetVersionWithStateBuilder()
                .versionId(from.versionId())
                .actor(from.actor())
                .updatedAt(from.updatedAt())
                .state(from.state());
    }

    public GitHubRulesetVersionWithStateBuilder versionId(final long versionId) {
        this.versionId = versionId;
        return this;
    }

    public GitHubRulesetVersionWithStateBuilder actor(final GitHubRulesetVersionActor actor) {
        this.actor = actor;
        return this;
    }

    public GitHubRulesetVersionWithStateBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubRulesetVersionWithStateBuilder state(final GitHubRepositoryRuleset state) {
        this.state = state;
        return this;
    }

    public GitHubRulesetVersionWithState build() {
        return new GitHubRulesetVersionWithState(versionId, actor, updatedAt, state);
    }
}
