package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubRulesetVersionBuilder {

    private long versionId;
    private GitHubRulesetVersionActor actor;
    private Instant updatedAt;

    private GitHubRulesetVersionBuilder() {}

    public static GitHubRulesetVersionBuilder builder() {
        return new GitHubRulesetVersionBuilder();
    }

    public static GitHubRulesetVersionBuilder builder(final GitHubRulesetVersion from) {
        return new GitHubRulesetVersionBuilder()
                .versionId(from.versionId())
                .actor(from.actor())
                .updatedAt(from.updatedAt());
    }

    public GitHubRulesetVersionBuilder versionId(final long versionId) {
        this.versionId = versionId;
        return this;
    }

    public GitHubRulesetVersionBuilder actor(final GitHubRulesetVersionActor actor) {
        this.actor = actor;
        return this;
    }

    public GitHubRulesetVersionBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubRulesetVersion build() {
        return new GitHubRulesetVersion(versionId, actor, updatedAt);
    }
}
